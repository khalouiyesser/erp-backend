package tn.khalouisoft.erp_backend.dtos.employee

import tn.khalouisoft.erp_backend.entities.models.Employe
import java.math.BigDecimal
import java.time.LocalDate

data class EmployeResponse(
    val id: Long,
    val matricule: String,
    val nom: String,
    val poste: String,
    val departement: String,
    val salaire: BigDecimal,
    val dateEmbauche: LocalDate,
    val email: String,
    val telephone: String,
    val statut: String
)

fun Employe.toResponse() = EmployeResponse(
    id = id, matricule = matricule, nom = nom, poste = poste,
    departement = departement, salaire = salaire,
    dateEmbauche = dateEmbauche, email = email,
    telephone = telephone, statut = statut.name.lowercase()
)
