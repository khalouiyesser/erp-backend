package tn.khalouisoft.erp_backend.dtos.vente

import java.math.BigDecimal

data class LigneVenteRequest(
    val produitId: Long,
    val quantite: Int,
    val prixUnitaire: BigDecimal
)