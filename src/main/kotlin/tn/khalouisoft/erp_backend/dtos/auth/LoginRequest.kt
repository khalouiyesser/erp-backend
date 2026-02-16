package tn.khalouisoft.erp_backend.dtos.auth

data class LoginRequest(
    val email: String,
    val password: String
)
