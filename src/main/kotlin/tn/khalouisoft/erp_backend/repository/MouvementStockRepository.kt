package tn.khalouisoft.erp_backend.repository

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import tn.khalouisoft.erp_backend.entities.ennums.TypeMouvement
import tn.khalouisoft.erp_backend.entities.models.MouvementStock
import java.time.LocalDate

@Repository
interface MouvementStockRepository : JpaRepository<MouvementStock, Long> {
    fun findByProduitId(produitId: Long): List<MouvementStock>
    fun findByType(type: TypeMouvement): List<MouvementStock>
    fun findByDateBetween(debut: LocalDate, fin: LocalDate): List<MouvementStock>
    fun findAllByOrderByDateDesc(): List<MouvementStock>
}