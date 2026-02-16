package tn.khalouisoft.erp_backend.dtos.vente

import java.time.LocalDate

data class VenteRequest(
    val clientId: Long,
    val date: LocalDate = LocalDate.now(),
    val lignes: List<LigneVenteRequest>,
    val statut: String = "EN_ATTENTE"
)