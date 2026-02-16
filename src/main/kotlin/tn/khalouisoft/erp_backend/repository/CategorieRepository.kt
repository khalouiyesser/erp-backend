package tn.khalouisoft.erp_backend.repository

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import tn.khalouisoft.erp_backend.entities.models.Categorie
import java.util.Optional

@Repository
interface CategorieRepository : JpaRepository<Categorie, Long> {
    fun findByNom(nom: String): Optional<Categorie>
    fun existsByNom(nom: String): Boolean
}