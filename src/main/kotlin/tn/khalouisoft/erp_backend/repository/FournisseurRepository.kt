package tn.khalouisoft.erp_backend.repository

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import tn.khalouisoft.erp_backend.entities.models.Fournisseur


@Repository
interface FournisseurRepository : JpaRepository<Fournisseur, Long> {
    fun findByNomContainingIgnoreCase(nom: String): List<Fournisseur>
}
