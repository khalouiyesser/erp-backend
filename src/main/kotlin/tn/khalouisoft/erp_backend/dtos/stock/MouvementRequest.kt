package tn.khalouisoft.erp_backend.dtos.stock

data class MouvementRequest(
    val produitId: Long,
    val type: String,         // "ENTREE" ou "SORTIE"
    val quantite: Int,
    val reference: String = "",
    val motif: String = ""
)