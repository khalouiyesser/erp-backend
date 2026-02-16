package tn.khalouisoft.erp_backend.dtos.vente

import tn.khalouisoft.erp_backend.entities.models.Vente
import java.math.BigDecimal
import java.time.LocalDate

data class VenteResponse(
    val id: Long,
    val reference: String,
    val client: String,
    val clientId: Long?,
    val date: LocalDate,
    val lignes: List<LigneVenteResponse>,
    val sousTotal: BigDecimal,
    val tva: BigDecimal,
    val total: BigDecimal,
    val statut: String
)

fun Vente.toResponse() = VenteResponse(
    id = id, reference = reference,
    client = client?.nom ?: "", clientId = client?.id,
    date = date,
    lignes = lignes.map { it.toResponse() },
    sousTotal = sousTotal, tva = tva, total = total,
    statut = statut.name.lowercase()
)