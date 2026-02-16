package tn.khalouisoft.erp_backend.services

import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import tn.khalouisoft.erp_backend.dtos.charge.ChargeRequest
import tn.khalouisoft.erp_backend.dtos.charge.ChargeResponse
import tn.khalouisoft.erp_backend.dtos.charge.toResponse
import tn.khalouisoft.erp_backend.entities.ennums.FrequenceCharge
import tn.khalouisoft.erp_backend.entities.ennums.StatutCharge
import tn.khalouisoft.erp_backend.entities.models.Charge
import tn.khalouisoft.erp_backend.repository.ChargeRepository
import java.time.LocalDate

@Service
@Transactional
class ChargeService(private val chargeRepository: ChargeRepository) {

    fun findAll(): List<ChargeResponse> = chargeRepository.findAll().map { it.toResponse() }

    fun create(request: ChargeRequest): ChargeResponse {
        val charge = Charge(
            libelle = request.libelle, categorie = request.categorie,
            montant = request.montant,
            frequence = FrequenceCharge.valueOf(request.frequence.uppercase()),
            dateProchaine = request.dateProchaine,
            statut = StatutCharge.valueOf(request.statut.uppercase())
        )
        return chargeRepository.save(charge).toResponse()
    }

    fun update(id: Long, request: ChargeRequest): ChargeResponse {
        val charge = chargeRepository.findById(id)
            .orElseThrow { RuntimeException("Charge introuvable: $id") }
        charge.apply {
            libelle = request.libelle; categorie = request.categorie
            montant = request.montant
            frequence = FrequenceCharge.valueOf(request.frequence.uppercase())
            dateProchaine = request.dateProchaine
            statut = StatutCharge.valueOf(request.statut.uppercase())
        }
        return chargeRepository.save(charge).toResponse()
    }

    fun marquerPayee(id: Long): ChargeResponse {
        val charge = chargeRepository.findById(id).orElseThrow { RuntimeException("Charge introuvable: $id") }
        charge.statut = StatutCharge.PAYEE
        return chargeRepository.save(charge).toResponse()
    }

    fun delete(id: Long) = chargeRepository.deleteById(id)

    fun stats() = mapOf(
        "totalMensuel" to chargeRepository.sumChargesMensuelles(),
        "enAttente" to chargeRepository.findByStatut(StatutCharge.EN_ATTENTE).size,
        "alertes" to chargeRepository.findByDateProchaineBeforeAndStatut(
            LocalDate.now().plusDays(7), StatutCharge.EN_ATTENTE
        ).size
    )
}