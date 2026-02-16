package tn.khalouisoft.erp_backend.dtos.categorie

import tn.khalouisoft.erp_backend.entities.models.Categorie

data class CategorieRequest(val nom: String)
data class CategorieResponse(val id: Long, val nom: String)
fun Categorie.toResponse() = CategorieResponse(id, nom)
