package tn.khalouisoft.erp_backend.dtos.dashboard

import java.math.BigDecimal

data class DashboardResponse(
    val chiffreAffaires: BigDecimal,
    val totalClients: Long,
    val totalVentes: Long,
    val totalProduits: Long,
    val stockAlerte: Int,
    val facturesEnAttente: BigDecimal,
    val masseSalariale: BigDecimal,
    val totalDebits: BigDecimal,
    val totalCredits: BigDecimal,
    val resultat: BigDecimal
)
