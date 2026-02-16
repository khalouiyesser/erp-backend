package tn.khalouisoft.erp_backend.dtos.fournisseur

data class FournisseurRequest(
    val nom: String,
    val email: String = "",
    val telephone: String = "",
    val ville: String = ""
)
