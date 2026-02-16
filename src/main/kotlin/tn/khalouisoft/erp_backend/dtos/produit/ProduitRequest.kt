package tn.khalouisoft.erp_backend.dtos.produit

import java.math.BigDecimal

data class ProduitRequest(
    val reference: String,
    val nom: String,
    val categorieId: Long,
    val prixAchat: BigDecimal,
    val prixVente: BigDecimal,
    val stock: Int,
    val stockMin: Int,
    val unite: String = "pièce"
)

