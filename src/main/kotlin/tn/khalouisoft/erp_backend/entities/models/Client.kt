package tn.khalouisoft.erp_backend.entities.models

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import tn.khalouisoft.erp_backend.entities.ennums.StatutClient
import java.math.BigDecimal
import java.time.LocalDate

@Entity
@Table(name = "clients")
data class Client(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(nullable = false)
    var nom: String = "",

    @Column(unique = true)
    var email: String = "",

    var telephone: String = "",
    var ville: String = "",

    @Enumerated(EnumType.STRING)
    var statut: StatutClient = StatutClient.ACTIF,

    @Column(name = "total_achats", precision = 15, scale = 3)
    var totalAchats: BigDecimal = BigDecimal.ZERO,

    @Column(name = "date_creation")
    val dateCreation: LocalDate = LocalDate.now()
)