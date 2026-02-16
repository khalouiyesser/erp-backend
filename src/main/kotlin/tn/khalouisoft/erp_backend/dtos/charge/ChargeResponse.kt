package tn.khalouisoft.erp_backend.dtos.charge

import tn.khalouisoft.erp_backend.entities.models.Charge
import java.math.BigDecimal
import java.time.LocalDate

data class ChargeResponse(
    val id: Long,
    val libelle: String,
    val categorie: String,
    val montant: BigDecimal,
    val frequence: String,
    val dateProchaine: LocalDate,
    val statut: String
)

fun Charge.toResponse() = ChargeResponse(
    id = id, libelle = libelle, categorie = categorie,
    montant = montant, frequence = frequence.name.lowercase(),
    dateProchaine = dateProchaine, statut = statut.name.lowercase()
)