package tn.khalouisoft.erp_backend.dtos.employee

import java.math.BigDecimal
import java.time.LocalDate

data class EmployeRequest(
    val matricule: String,
    val nom: String,
    val poste: String,
    val departement: String,
    val salaire: BigDecimal,
    val dateEmbauche: LocalDate,
    val email: String = "",
    val telephone: String = "",
    val statut: String = "ACTIF"
)