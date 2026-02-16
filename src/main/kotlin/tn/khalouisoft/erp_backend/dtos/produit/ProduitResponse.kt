package tn.khalouisoft.erp_backend.dtos.produit

import tn.khalouisoft.erp_backend.entities.models.Produit
import java.math.BigDecimal

data class ProduitResponse(
    val id: Long,
    val reference: String,
    val nom: String,
    val categorie: String,
    val categorieId: Long?,
    val prixAchat: BigDecimal,
    val prixVente: BigDecimal,
    val stock: Int,
    val stockMin: Int,
    val unite: String,
    val stockBas: Boolean
)

fun Produit.toResponse() = ProduitResponse(
    id = id, reference = reference, nom = nom,
    categorie = categorie?.nom ?: "",
    categorieId = categorie?.id,
    prixAchat = prixAchat, prixVente = prixVente,
    stock = stock, stockMin = stockMin, unite = unite,
    stockBas = stock <= stockMin
)
