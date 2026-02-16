package tn.khalouisoft.erp_backend.repository

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.stereotype.Repository
import tn.khalouisoft.erp_backend.entities.models.Produit
import java.util.Optional

@Repository
interface ProduitRepository : JpaRepository<Produit, Long> {
    fun findByReference(reference: String): Optional<Produit>
    fun existsByReference(reference: String): Boolean
    fun findByNomContainingIgnoreCase(nom: String): List<Produit>
    fun findByCategorieId(categorieId: Long): List<Produit>

    @Query("SELECT p FROM Produit p WHERE p.stock <= p.stockMin")
    fun findProduitsStockBas(): List<Produit>
}