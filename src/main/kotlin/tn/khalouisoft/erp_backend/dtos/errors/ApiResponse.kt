package tn.khalouisoft.erp_backend.dtos.errors

data class ApiResponse<T>(
    val success: Boolean,
    val message: String,
    val data: T? = null
)