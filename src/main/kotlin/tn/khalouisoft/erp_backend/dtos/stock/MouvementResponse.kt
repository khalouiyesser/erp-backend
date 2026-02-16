package tn.khalouisoft.erp_backend.dtos.stock

import tn.khalouisoft.erp_backend.entities.models.MouvementStock
import java.time.LocalDate

data class MouvementResponse(
    val id: Long,
    val produit: String,
    val produitId: Long?,
    val type: String,
    val quantite: Int,
    val date: LocalDate,
    val reference: String,
    val motif: String
)

fun MouvementStock.toResponse() = MouvementResponse(
    id = id, produit = produit?.nom ?: "",
    produitId = produit?.id, type = type.name.lowercase(),
    quantite = quantite, date = date,
    reference = reference, motif = motif
)