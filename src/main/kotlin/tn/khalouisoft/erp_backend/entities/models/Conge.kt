package tn.khalouisoft.erp_backend.entities.models

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import tn.khalouisoft.erp_backend.entities.ennums.StatutConge
import java.time.LocalDate

@Entity
@Table(name = "conges")
data class Conge(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "employe_id", nullable = false)
    var employe: Employe? = null,

    var type: String = "Congé annuel",

    @Column(name = "date_debut")
    var dateDebut: LocalDate = LocalDate.now(),

    @Column(name = "date_fin")
    var dateFin: LocalDate = LocalDate.now(),

    var jours: Int = 0,

    @Enumerated(EnumType.STRING)
    var statut: StatutConge = StatutConge.EN_ATTENTE
)
