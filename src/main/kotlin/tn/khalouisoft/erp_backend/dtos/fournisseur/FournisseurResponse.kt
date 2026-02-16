package tn.khalouisoft.erp_backend.dtos.fournisseur

import tn.khalouisoft.erp_backend.entities.models.Fournisseur

data class FournisseurResponse(
    val id: Long, val nom: String,
    val email: String, val telephone: String, val ville: String
)

fun Fournisseur.toResponse() = FournisseurResponse(id, nom, email, telephone, ville)

