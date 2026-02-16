package tn.khalouisoft.erp_backend.entities.models

import jakarta.persistence.CascadeType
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
import jakarta.persistence.OneToMany
import jakarta.persistence.Table
import tn.khalouisoft.erp_backend.entities.ennums.StatutVente
import java.math.BigDecimal
import java.time.LocalDate

@Entity
@Table(name = "ventes")
data class Vente(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(unique = true, nullable = false)
    var reference: String = "",

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "client_id", nullable = false)
    var client: Client? = null,

    var date: LocalDate = LocalDate.now(),

    @OneToMany(mappedBy = "vente", cascade = [CascadeType.ALL], orphanRemoval = true)
    var lignes: MutableList<LigneVente> = mutableListOf(),

    @Column(name = "sous_total", precision = 15, scale = 3)
    var sousTotal: BigDecimal = BigDecimal.ZERO,

    @Column(precision = 15, scale = 3)
    var tva: BigDecimal = BigDecimal.ZERO,

    @Column(precision = 15, scale = 3)
    var total: BigDecimal = BigDecimal.ZERO,

    @Enumerated(EnumType.STRING)
    var statut: StatutVente = StatutVente.EN_ATTENTE
)