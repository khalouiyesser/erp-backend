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
@Table(name = "produits")
data class Produit(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(unique = true, nullable = false)
    var reference: String = "",

    @Column(nullable = false)
    var nom: String = "",

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "categorie_id")
    var categorie: Categorie? = null,

    @Column(name = "prix_achat", precision = 15, scale = 3)
    var prixAchat: BigDecimal = BigDecimal.ZERO,

    @Column(name = "prix_vente", precision = 15, scale = 3)
    var prixVente: BigDecimal = BigDecimal.ZERO,

    var stock: Int = 0,

    @Column(name = "stock_min")
    var stockMin: Int = 0,

    var unite: String = "pièce"
)