package tn.khalouisoft.erp_backend.dtos.vente

import tn.khalouisoft.erp_backend.entities.models.LigneVente
import java.math.BigDecimal

data class LigneVenteResponse(
    val id: Long,
    val produit: String,
    val produitId: Long?,
    val quantite: Int,
    val prixUnitaire: BigDecimal,
    val montant: BigDecimal
)

fun LigneVente.toResponse() = LigneVenteResponse(
    id = id, produit = produit?.nom ?: "",
    produitId = produit?.id, quantite = quantite,
    prixUnitaire = prixUnitaire, montant = montant
)