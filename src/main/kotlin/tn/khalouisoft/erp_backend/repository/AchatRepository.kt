package tn.khalouisoft.erp_backend.repository

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.stereotype.Repository
import tn.khalouisoft.erp_backend.entities.ennums.StatutAchat
import tn.khalouisoft.erp_backend.entities.models.Achat
import java.math.BigDecimal

@Repository
interface AchatRepository : JpaRepository<Achat, Long> {
    fun findByStatut(statut: StatutAchat): List<Achat>
    fun findByFournisseurId(fournisseurId: Long): List<Achat>
    fun findAllByOrderByDateDesc(): List<Achat>

    @Query("SELECT COALESCE(SUM(a.total), 0) FROM Achat a")
    fun sumTotalAchats(): BigDecimal
}