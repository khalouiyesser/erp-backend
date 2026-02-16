package tn.khalouisoft.erp_backend.dtos.achat

import tn.khalouisoft.erp_backend.entities.models.Achat
import java.math.BigDecimal
import java.time.LocalDate

data class AchatResponse(
    val id: Long,
    val reference: String,
    val fournisseur: String,
    val fournisseurId: Long?,
    val date: LocalDate,
    val lignes: List<LigneAchatResponse>,
    val sousTotal: BigDecimal,
    val tva: BigDecimal,
    val total: BigDecimal,
    val statut: String
)

fun Achat.toResponse() = AchatResponse(
    id = id, reference = reference,
    fournisseur = fournisseur?.nom ?: "", fournisseurId = fournisseur?.id,
    date = date,
    lignes = lignes.map { it.toResponse() },
    sousTotal = sousTotal, tva = tva, total = total,
    statut = statut.name.lowercase()
)