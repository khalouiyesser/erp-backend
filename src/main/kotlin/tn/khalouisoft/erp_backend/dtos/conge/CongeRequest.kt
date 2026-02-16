package tn.khalouisoft.erp_backend.dtos.conge

import java.time.LocalDate

data class CongeRequest(
    val employeId: Long,
    val type: String = "Congé annuel",
    val dateDebut: LocalDate,
    val dateFin: LocalDate,
    val jours: Int
)