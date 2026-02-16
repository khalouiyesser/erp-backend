package tn.khalouisoft.erp_backend.dtos.achat

import java.time.LocalDate

data class AchatRequest(
    val fournisseurId: Long,
    val date: LocalDate = LocalDate.now(),
    val lignes: List<LigneAchatRequest>,
    val statut: String = "EN_ATTENTE"
)