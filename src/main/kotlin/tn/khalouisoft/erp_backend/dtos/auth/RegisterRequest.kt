package tn.khalouisoft.erp_backend.dtos.auth

import tn.khalouisoft.erp_backend.entities.ennums.UserRole

data class RegisterRequest(
    val nom: String,
    val email: String,
    val password: String,
    val role: UserRole = UserRole.ADMIN
)
