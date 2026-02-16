package tn.khalouisoft.erp_backend.dtos.auth



data class UserDto(
    val id: Long,
    val nom: String,
    val email: String,
    val role: String
)