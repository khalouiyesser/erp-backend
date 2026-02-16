package tn.khalouisoft.erp_backend.entities.models

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import tn.khalouisoft.erp_backend.entities.ennums.FrequenceCharge
import tn.khalouisoft.erp_backend.entities.ennums.StatutCharge
import java.math.BigDecimal
import java.time.LocalDate

@Entity
@Table(name = "charges")
data class Charge(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(nullable = false)
    var libelle: String = "",

    var categorie: String = "",

    @Column(precision = 15, scale = 3)
    var montant: BigDecimal = BigDecimal.ZERO,

    @Enumerated(EnumType.STRING)
    var frequence: FrequenceCharge = FrequenceCharge.MENSUELLE,

    @Column(name = "date_prochaine")
    var dateProchaine: LocalDate = LocalDate.now(),

    @Enumerated(EnumType.STRING)
    var statut: StatutCharge = StatutCharge.EN_ATTENTE
)