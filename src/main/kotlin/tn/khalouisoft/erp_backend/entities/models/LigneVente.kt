package tn.khalouisoft.erp_backend.entities.models

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.math.BigDecimal


@Entity
@Table(name = "lignes_vente")
data class LigneVente(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vente_id")
    var vente: Vente? = null,

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "produit_id")
    var produit: Produit? = null,

    var quantite: Int = 0,

    @Column(name = "prix_unitaire", precision = 15, scale = 3)
    var prixUnitaire: BigDecimal = BigDecimal.ZERO,

    @Column(precision = 15, scale = 3)
    var montant: BigDecimal = BigDecimal.ZERO
)
