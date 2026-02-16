package tn.khalouisoft.erp_backend.dtos.charge

import java.math.BigDecimal
import java.time.LocalDate


data class ChargeRequest(
    val libelle: String,
    val categorie: String,
    val montant: BigDecimal,
    val frequence: String = "MENSUELLE",
    val dateProchaine: LocalDate,
    val statut: String = "EN_ATTENTE"
)
