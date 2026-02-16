package tn.khalouisoft.erp_backend.dtos.client

import tn.khalouisoft.erp_backend.entities.models.Client
import java.math.BigDecimal
import java.time.LocalDate

data class ClientResponse(
    val id: Long,
    val nom: String,
    val email: String,
    val telephone: String,
    val ville: String,
    val statut: String,
    val totalAchats: BigDecimal,
    val dateCreation: LocalDate
)

fun Client.toResponse() = ClientResponse(
    id = id, nom = nom, email = email, telephone = telephone,
    ville = ville, statut = statut.name.lowercase(),
    totalAchats = totalAchats, dateCreation = dateCreation
)