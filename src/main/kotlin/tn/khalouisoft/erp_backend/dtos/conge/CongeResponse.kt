package tn.khalouisoft.erp_backend.dtos.conge

import tn.khalouisoft.erp_backend.entities.models.Conge
import java.time.LocalDate

data class CongeResponse(
    val id: Long,
    val employe: String,
    val employeId: Long?,
    val type: String,
    val dateDebut: LocalDate,
    val dateFin: LocalDate,
    val jours: Int,
    val statut: String
)

fun Conge.toResponse() = CongeResponse(
    id = id, employe = employe?.nom ?: "",
    employeId = employe?.id, type = type,
    dateDebut = dateDebut, dateFin = dateFin,
    jours = jours, statut = statut.name.lowercase()
)