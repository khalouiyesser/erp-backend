package tn.khalouisoft.erp_backend.entities.models

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import tn.khalouisoft.erp_backend.entities.ennums.StatutEmploye
import java.math.BigDecimal
import java.time.LocalDate


@Entity
@Table(name = "employes")
data class Employe(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(unique = true, nullable = false)
    var matricule: String = "",

    @Column(nullable = false)
    var nom: String = "",

    var poste: String = "",
    var departement: String = "",

    @Column(precision = 15, scale = 3)
    var salaire: BigDecimal = BigDecimal.ZERO,

    @Column(name = "date_embauche")
    var dateEmbauche: LocalDate = LocalDate.now(),

    @Enumerated(EnumType.STRING)
    var statut: StatutEmploye = StatutEmploye.ACTIF,

    var email: String = "",
    var telephone: String = ""
)
