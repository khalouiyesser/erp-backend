package tn.khalouisoft.erp_backend.entities.models

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import tn.khalouisoft.erp_backend.entities.ennums.TypeEcriture
import java.math.BigDecimal
import java.time.LocalDate

@Entity
@Table(name = "ecritures_comptables")
data class EcritureComptable(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    var date: LocalDate = LocalDate.now(),
    var libelle: String = "",
    var compte: String = "",

    @Column(precision = 15, scale = 3)
    var debit: BigDecimal = BigDecimal.ZERO,

    @Column(precision = 15, scale = 3)
    var credit: BigDecimal = BigDecimal.ZERO,

    @Enumerated(EnumType.STRING)
    var type: TypeEcriture = TypeEcriture.AUTRE
)