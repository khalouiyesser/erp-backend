package tn.khalouisoft.erp_backend.dtos.auth

data class AuthResponse(
    val token: String,
    val user: UserDto
)