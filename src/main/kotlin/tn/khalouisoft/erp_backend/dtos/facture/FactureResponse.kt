package tn.khalouisoft.erp_backend.dtos.facture

import tn.khalouisoft.erp_backend.entities.models.Facture
import java.math.BigDecimal
import java.time.LocalDate

data class FactureResponse(
    val id: Long,
    val numero: String,
    val client: String,
    val clientId: Long?,
    val venteRef: String,
    val dateEmission: LocalDate,
    val dateEcheance: LocalDate,
    val montantHT: BigDecimal,
    val tva: BigDecimal,
    val montantTTC: BigDecimal,
    val statut: String
)

fun Facture.toResponse() = FactureResponse(
    id = id, numero = numero,
    client = client?.nom ?: "", clientId = client?.id,
    venteRef = vente?.reference ?: "",
    dateEmission = dateEmission, dateEcheance = dateEcheance,
    montantHT = montantHT, tva = tva, montantTTC = montantTTC,
    statut = statut.name.lowercase()
)
