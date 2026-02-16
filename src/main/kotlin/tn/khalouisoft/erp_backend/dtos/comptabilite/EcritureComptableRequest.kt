package tn.khalouisoft.erp_backend.dtos.comptabilite

import java.math.BigDecimal
import java.time.LocalDate

data class EcritureComptableRequest(
    val date: LocalDate = LocalDate.now(),
    val libelle: String,
    val compte: String,
    val debit: BigDecimal = BigDecimal.ZERO,
    val credit: BigDecimal = BigDecimal.ZERO,
    val type: String = "AUTRE"
)
