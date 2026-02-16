package tn.khalouisoft.erp_backend.services

import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import tn.khalouisoft.erp_backend.dtos.facture.FactureResponse
import tn.khalouisoft.erp_backend.dtos.facture.toResponse
import tn.khalouisoft.erp_backend.entities.ennums.StatutFacture
import tn.khalouisoft.erp_backend.entities.models.Facture
import tn.khalouisoft.erp_backend.repository.FactureRepository
import tn.khalouisoft.erp_backend.repository.VenteRepository
import java.time.LocalDate

@Service
@Transactional
class FactureService(
    private val factureRepository: FactureRepository,
    private val venteRepository: VenteRepository
) {
    fun findAll(): List<FactureResponse> = factureRepository.findAllByOrderByDateEmissionDesc().map { it.toResponse() }

    fun findById(id: Long): FactureResponse = factureRepository.findById(id)
        .orElseThrow { RuntimeException("Facture introuvable: $id") }.toResponse()

    fun createFromVente(venteId: Long): FactureResponse {
        val vente = venteRepository.findById(venteId)
            .orElseThrow { RuntimeException("Vente introuvable: $venteId") }

        val count = factureRepository.count()
        val facture = Facture(
            numero = "FAC-${LocalDate.now().year}-${String.format("%03d", count + 1)}",
            client = vente.client,
            vente = vente,
            montantHT = vente.sousTotal,
            tva = vente.tva,
            montantTTC = vente.total,
            dateEcheance = LocalDate.now().plusDays(30)
        )
        return factureRepository.save(facture).toResponse()
    }

    fun marquerPayee(id: Long): FactureResponse {
        val facture = factureRepository.findById(id).orElseThrow { RuntimeException("Facture introuvable: $id") }
        facture.statut = StatutFacture.PAYEE
        return factureRepository.save(facture).toResponse()
    }

    fun findEnRetard(): List<FactureResponse> =
        factureRepository.findByDateEcheanceBeforeAndStatut(LocalDate.now(), StatutFacture.EN_ATTENTE)
            .map { it.toResponse() }

    fun stats() = mapOf(
        "totalPayees" to factureRepository.sumMontantPayees(),
        "totalEnAttente" to factureRepository.sumMontantEnAttente()
    )
}
