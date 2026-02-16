package tn.khalouisoft.erp_backend.entities.models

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
import tn.khalouisoft.erp_backend.entities.ennums.TypeMouvement
import java.time.LocalDate

@Entity
@Table(name = "mouvements_stock")
data class MouvementStock(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "produit_id", nullable = false)
    var produit: Produit? = null,

    @Enumerated(EnumType.STRING)
    var type: TypeMouvement = TypeMouvement.ENTREE,

    var quantite: Int = 0,
    var date: LocalDate = LocalDate.now(),
    var reference: String = "",
    var motif: String = ""
)
