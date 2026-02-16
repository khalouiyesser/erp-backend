package tn.khalouisoft.erp_backend.dtos.achat

import tn.khalouisoft.erp_backend.entities.models.LigneAchat
import java.math.BigDecimal

data class LigneAchatResponse(
    val id: Long,
    val produit: String,
    val produitId: Long?,
    val quantite: Int,
    val prixUnitaire: BigDecimal,
    val montant: BigDecimal
)

fun LigneAchat.toResponse() = LigneAchatResponse(
    id = id, produit = produit?.nom ?: "",
    produitId = produit?.id, quantite = quantite,
    prixUnitaire = prixUnitaire, montant = montant
)