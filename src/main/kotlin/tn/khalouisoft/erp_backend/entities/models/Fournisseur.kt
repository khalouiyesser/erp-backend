package tn.khalouisoft.erp_backend.entities.models

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table

@Entity
@Table(name = "fournisseurs")
data class Fournisseur(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(nullable = false)
    var nom: String = "",

    var email: String = "",
    var telephone: String = "",
    var ville: String = ""
)
