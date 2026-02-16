package tn.khalouisoft.erp_backend.services

import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import tn.khalouisoft.erp_backend.dtos.vente.VenteRequest
import tn.khalouisoft.erp_backend.dtos.vente.VenteResponse
import tn.khalouisoft.erp_backend.dtos.vente.toResponse
import tn.khalouisoft.erp_backend.entities.ennums.StatutVente
import tn.khalouisoft.erp_backend.entities.models.LigneVente
import tn.khalouisoft.erp_backend.entities.models.Vente
import tn.khalouisoft.erp_backend.repository.ClientRepository
import tn.khalouisoft.erp_backend.repository.ProduitRepository
import tn.khalouisoft.erp_backend.repository.VenteRepository
import java.math.BigDecimal
import java.math.RoundingMode

@Service
@Transactional
class VenteService(
    private val venteRepository: VenteRepository,
    private val clientRepository: ClientRepository,
    private val produitRepository: ProduitRepository
) {
    fun findAll(): List<VenteResponse> = venteRepository.findAllByOrderByDateDesc().map { it.toResponse() }

    fun findById(id: Long): VenteResponse = venteRepository.findById(id)
        .orElseThrow { RuntimeException("Vente introuvable: $id") }.toResponse()

    fun create(request: VenteRequest): VenteResponse {
        val client = clientRepository.findById(request.clientId)
            .orElseThrow { RuntimeException("Client introuvable") }

        val vente = Vente(
            reference = genereReference("VTE", venteRepository.count()),
            client = client,
            date = request.date,
            statut = StatutVente.valueOf(request.statut.uppercase())
        )

        val lignes = request.lignes.map { l ->
            val produit = produitRepository.findById(l.produitId)
                .orElseThrow { RuntimeException("Produit introuvable: ${l.produitId}") }
            LigneVente(
                vente = vente,
                produit = produit,
                quantite = l.quantite,
                prixUnitaire = l.prixUnitaire,
                montant = l.prixUnitaire.multiply(BigDecimal(l.quantite))
            )
        }

        vente.lignes.addAll(lignes)
        vente.sousTotal = lignes.fold(java.math.BigDecimal.ZERO) { acc, l -> acc.add(l.montant) }
        vente.tva = vente.sousTotal.multiply(BigDecimal("0.20")).setScale(3, RoundingMode.HALF_UP)
        vente.total = vente.sousTotal.add(vente.tva)

        // Mettre à jour totalAchats du client
        client.totalAchats = client.totalAchats.add(vente.total)
        clientRepository.save(client)

        return venteRepository.save(vente).toResponse()
    }

    fun updateStatut(id: Long, statut: String): VenteResponse {
        val vente = venteRepository.findById(id).orElseThrow { RuntimeException("Vente introuvable: $id") }
        vente.statut = StatutVente.valueOf(statut.uppercase())
        return venteRepository.save(vente).toResponse()
    }

    fun delete(id: Long) = venteRepository.deleteById(id)

    fun stats() = mapOf(
        "total" to venteRepository.count(),
        "totalCA" to venteRepository.sumTotalPayees(),
        "enAttente" to venteRepository.countByStatut(StatutVente.EN_ATTENTE),
        "payees" to venteRepository.countByStatut(StatutVente.PAYEE)
    )


}

private fun genereReference(prefix: String, count: Long): String =
    "$prefix-${String.format("%03d", count + 1)}"
