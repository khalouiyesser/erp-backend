package tn.khalouisoft.erp_backend.services

import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import tn.khalouisoft.erp_backend.dtos.comptabilite.EcritureComptableResponse
import tn.khalouisoft.erp_backend.dtos.comptabilite.toResponse
import tn.khalouisoft.erp_backend.entities.models.EcritureComptable
import tn.khalouisoft.erp_backend.repository.EcritureComptableRepository

@Service
@Transactional
class EcritureService(private val ecritureRepository: EcritureComptableRepository) {

    fun findAll(): List<EcritureComptableResponse> =
        ecritureRepository.findAllByOrderByDateDesc().map { it.toResponse() }

    fun create(request: EcritureComptable): EcritureComptableResponse {
        val ecriture = EcritureComptable(
            date = request.date,
            libelle = request.libelle,
            compte = request.compte,
            debit = request.debit,
            credit = request.credit,
            type = request.type // ✅ déjà un TypeEcriture, pas besoin de valueOf
        )
        return ecritureRepository.save(ecriture).toResponse()
    }

    fun delete(id: Long) = ecritureRepository.deleteById(id)

    fun stats() = mapOf(
        "totalDebits" to (ecritureRepository.sumTotalDebits() ?: java.math.BigDecimal.ZERO),
        "totalCredits" to (ecritureRepository.sumTotalCredits() ?: java.math.BigDecimal.ZERO),
        "resultat" to (
                (ecritureRepository.sumTotalCredits() ?: java.math.BigDecimal.ZERO)
                    .subtract(ecritureRepository.sumTotalDebits() ?: java.math.BigDecimal.ZERO)
                )
    )
}