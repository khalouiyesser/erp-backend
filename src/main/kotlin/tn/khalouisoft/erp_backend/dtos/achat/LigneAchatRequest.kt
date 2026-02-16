package tn.khalouisoft.erp_backend.dtos.achat

import java.math.BigDecimal

data class LigneAchatRequest(
    val produitId: Long,
    val quantite: Int,
    val prixUnitaire: BigDecimal
)
