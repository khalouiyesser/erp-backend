package tn.khalouisoft.erp_backend.dtos.comptabilite

import tn.khalouisoft.erp_backend.entities.models.EcritureComptable
import java.math.BigDecimal
import java.time.LocalDate

data class EcritureComptableResponse(
    val id: Long,
    val date: LocalDate,
    val libelle: String,
    val compte: String,
    val debit: BigDecimal,
    val credit: BigDecimal,
    val type: String
)
fun EcritureComptable.toResponse() = EcritureComptableResponse(
    id = id, date = date, libelle = libelle, compte = compte,
    debit = debit, credit = credit, type = type.name.lowercase()
)
