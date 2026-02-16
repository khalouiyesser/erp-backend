package tn.khalouisoft.erp_backend.dtos.client

data class ClientRequest(
    val nom: String,
    val email: String,
    val telephone: String = "",
    val ville: String = "",
    val statut: String = "ACTIF"
)

