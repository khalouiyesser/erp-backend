package tn.khalouisoft.erp_backend.controllers

import com.fasterxml.jackson.databind.ObjectMapper
import org.slf4j.LoggerFactory
import org.springframework.http.MediaType
import org.springframework.scheduling.annotation.Scheduled
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.web.bind.annotation.*
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter
import tn.khalouisoft.erp_backend.entities.ennums.StatutCharge
import tn.khalouisoft.erp_backend.entities.ennums.StatutConge
import tn.khalouisoft.erp_backend.entities.ennums.StatutFacture
import tn.khalouisoft.erp_backend.entities.models.NotificationPayload
import tn.khalouisoft.erp_backend.repository.*
import tn.khalouisoft.erp_backend.security.JwtService
import tn.khalouisoft.erp_backend.services.SseManager
import java.time.LocalDate
import java.time.temporal.ChronoUnit


// ─────────────────────────────────────────────────────────────
//  CONTROLLER SSE
// ─────────────────────────────────────────────────────────────

@RestController
@RequestMapping("/api/notifications")
@CrossOrigin(origins = ["http://localhost:5173", "http://localhost:3000"])
class NotificationController(
    private val sseManager: SseManager,
    private val jwtService:  JwtService,
    private val produitRepo: ProduitRepository,
    private val factureRepo: FactureRepository,
    private val congeRepo:   CongeRepository,
    private val chargeRepo:  ChargeRepository,
    private val venteRepo:   VenteRepository,
) {
    private val log    = LoggerFactory.getLogger(NotificationController::class.java)
    private val mapper = ObjectMapper()

    companion object {
        const val SSE_TIMEOUT_MS     = 30L * 60L * 1000L
        const val DELAI_ALERTE_JOURS = 7L
    }

    @GetMapping("/stream", produces = [MediaType.TEXT_EVENT_STREAM_VALUE])
    fun stream(@RequestParam token: String): SseEmitter {

        // ✅ Vraie signature JwtService : extractEmail() + isTokenValid(token, email)
        val userId: String = try {
            val email = jwtService.extractEmail(token)
                ?: throw IllegalArgumentException("Token sans email")
            if (!jwtService.isTokenValid(token, email))
                throw IllegalArgumentException("Token expiré ou invalide")
            email
        } catch (e: Exception) {
            log.warn("[SSE] Token invalide — ${e.message}")
            return SseEmitter(0L).also {
                it.completeWithError(Exception("401 Unauthorized"))
            }
        }

        val emitter = SseEmitter(SSE_TIMEOUT_MS)
        sseManager.register(userId, emitter)

        try {
            emitter.send(
                SseEmitter.event()
                    .name("connected")
                    .data(
                        mapper.writeValueAsString(mapOf(
                            "message"    to "Push notifications actives",
                            "userId"     to userId,
                            "serverTime" to System.currentTimeMillis()
                        )),
                        MediaType.APPLICATION_JSON
                    )
                    .build()
            )
            scanEtPusher(userId)
        } catch (e: Exception) {
            log.error("[SSE] Erreur envoi connected: ${e.message}")
        }

        return emitter
    }

    @PostMapping("/scan")
    fun scanManuel(): Map<String, Any> {
        val userId = getCurrentUserId()
        log.info("[SSE] Scan manuel déclenché par $userId")
        val count = scanEtPusher(userId)
        return mapOf("scanned" to true, "alertesSentCount" to count)
    }

    @GetMapping("/status")
    fun status(): Map<String, Any> {
        val userId = getCurrentUserId()
        return mapOf(
            "connected"    to sseManager.isConnected(userId),
            "totalClients" to sseManager.countAll(),
            "userId"       to userId
        )
    }

    @PostMapping("/test")
    fun testNotif(
        @RequestParam(defaultValue = "info")    severity: String,
        @RequestParam(defaultValue = "Test")    title:    String,
        @RequestParam(defaultValue = "Message") message:  String,
        @RequestParam(defaultValue = "/")       link:     String
    ): Map<String, Any> {
        val userId = getCurrentUserId()
        sseManager.sendToUser(userId, "notification",
            NotificationPayload(severity, title, message, link))
        return mapOf("sent" to true, "to" to userId)
    }

    @Scheduled(fixedDelay = 10 * 60 * 1000, initialDelay = 60 * 1000)
    fun scanScheduled() {
        if (sseManager.countAll() == 0) return
        log.info("[SSE] Scan auto → ${sseManager.countAll()} client(s)")
        scanEtBroadcast()
    }

    @Scheduled(fixedDelay = 30_000)
    fun heartbeat() { sseManager.heartbeatAll() }

    // ─────────────────────────────────────────────────────────
    private fun scanEtPusher(userId: String): Int {
        var count = 0

        // 1. Stock bas
        runCatching {
            val bas = produitRepo.findProduitsStockBas()
            if (bas.isNotEmpty()) {
                sseManager.sendToUser(userId, "stock_bas", mapOf(
                    "count"    to bas.size,
                    "produits" to bas.map { it.nom }.take(5)
                ))
                count++
            }
        }.onFailure { log.warn("[SSE] Erreur scan stock: ${it.message}") }

        // 2. Factures en retard — non payées dont l'échéance est dépassée
        // ✅ StatutFacture importé depuis entities.ennums (plus de préfixe inline)
        runCatching {
            val retard = factureRepo.findByDateEcheanceBeforeAndStatutNot(
                LocalDate.now(), StatutFacture.PAYEE
            )
            if (retard.isNotEmpty()) {
                sseManager.sendToUser(userId, "facture_retard", mapOf(
                    "count"   to retard.size,
                    "montant" to retard.sumOf { it.montantTTC }
                ))
                count++
            }
        }.onFailure { log.warn("[SSE] Erreur scan factures: ${it.message}") }

        // 3. Congés en attente
        // ✅ Vrais champs de l'entité Conge : employe?.nom, jours, dateDebut
        runCatching {
            val conges = congeRepo.findByStatut(StatutConge.EN_ATTENTE)
            if (conges.isNotEmpty()) {
                conges.forEach { conge ->
                    sseManager.sendToUser(userId, "conge_demande", mapOf(
                        "employe" to (conge.employe?.nom ?: "Inconnu"),
                        "jours"   to conge.jours,
                        "debut"   to conge.dateDebut.toString()
                    ))
                }
                count++
            }
        }.onFailure { log.warn("[SSE] Erreur scan congés: ${it.message}") }

        // 4. Charges urgentes — non payées à échéance dans les 7 jours
        // ✅ Vrais champs de l'entité Charge : libelle, montant, dateProchaine
        runCatching {
            val deadline = LocalDate.now().plusDays(DELAI_ALERTE_JOURS)
            val urgentes = chargeRepo.findByDateProchaineBeforeAndStatutNot(
                deadline, StatutCharge.PAYEE
            )
            urgentes.forEach { charge ->
                val jours = ChronoUnit.DAYS.between(LocalDate.now(), charge.dateProchaine)
                sseManager.sendToUser(userId, "charge_echeance", mapOf(
                    "libelle" to charge.libelle,
                    "montant" to charge.montant,
                    "jours"   to jours
                ))
                count++
            }
        }.onFailure { log.warn("[SSE] Erreur scan charges: ${it.message}") }

        return count
    }

    private fun scanEtBroadcast() {
        runCatching {
            val bas = produitRepo.findProduitsStockBas()
            if (bas.isNotEmpty())
                sseManager.broadcast("stock_bas", mapOf(
                    "count"    to bas.size,
                    "produits" to bas.map { it.nom }.take(5)
                ))
        }.onFailure { log.warn("[SSE] Erreur broadcast stock: ${it.message}") }

        runCatching {
            val retard = factureRepo.findByDateEcheanceBeforeAndStatutNot(
                LocalDate.now(), StatutFacture.PAYEE
            )
            if (retard.isNotEmpty())
                sseManager.broadcast("facture_retard", mapOf(
                    "count"   to retard.size,
                    "montant" to retard.sumOf { it.montantTTC }
                ))
        }.onFailure { log.warn("[SSE] Erreur broadcast factures: ${it.message}") }
    }

    // ─────────────────────────────────────────────────────────
    //  MÉTHODES PUBLIQUES — appelées par les services métier
    // ─────────────────────────────────────────────────────────

    fun notifierVenteCree(reference: String, clientNom: String, total: java.math.BigDecimal) {
        sseManager.broadcast("vente_creee", mapOf(
            "reference" to reference,
            "client"    to clientNom,
            "total"     to total
        ))
    }

    fun notifierAchatRecu(reference: String, fournisseurNom: String) {
        sseManager.broadcast("achat_recu", mapOf(
            "reference"   to reference,
            "fournisseur" to fournisseurNom
        ))
    }

    fun notifierCongeDemande(employeNom: String, jours: Int) {
        sseManager.broadcast("conge_demande", mapOf(
            "employe" to employeNom,
            "jours"   to jours
        ))
    }

    fun notifierTous(severity: String, title: String, message: String, link: String = "/") {
        sseManager.broadcast("notification",
            NotificationPayload(severity, title, message, link))
    }

    // ─────────────────────────────────────────────────────────
    private fun getCurrentUserId(): String =
        SecurityContextHolder.getContext().authentication?.name
            ?: throw IllegalStateException("Utilisateur non authentifié")
}