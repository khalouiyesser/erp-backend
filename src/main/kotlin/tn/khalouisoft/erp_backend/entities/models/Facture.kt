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
import jakarta.persistence.OneToOne
import jakarta.persistence.Table
import tn.khalouisoft.erp_backend.entities.ennums.StatutFacture
import java.math.BigDecimal
import java.time.LocalDate

@Entity
@Table(name = "factures")
data class Facture(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(unique = true, nullable = false)
    var numero: String = "",

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "client_id", nullable = false)
    var client: Client? = null,

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "vente_id")
    var vente: Vente? = null,

    @Column(name = "date_emission")
    var dateEmission: LocalDate = LocalDate.now(),

    @Column(name = "date_echeance")
    var dateEcheance: LocalDate = LocalDate.now().plusDays(30),

    @Column(name = "montant_ht", precision = 15, scale = 3)
    var montantHT: BigDecimal = BigDecimal.ZERO,

    @Column(precision = 15, scale = 3)
    var tva: BigDecimal = BigDecimal.ZERO,

    @Column(name = "montant_ttc", precision = 15, scale = 3)
    var montantTTC: BigDecimal = BigDecimal.ZERO,

    @Enumerated(EnumType.STRING)
    var statut: StatutFacture = StatutFacture.EN_ATTENTE
)
