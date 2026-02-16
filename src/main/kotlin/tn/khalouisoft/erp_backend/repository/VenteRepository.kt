package tn.khalouisoft.erp_backend.repository

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.stereotype.Repository
import tn.khalouisoft.erp_backend.entities.ennums.StatutVente
import tn.khalouisoft.erp_backend.entities.models.Vente
import java.math.BigDecimal
import java.time.LocalDate

@Repository
interface VenteRepository : JpaRepository<Vente, Long> {
    fun findByStatut(statut: StatutVente): List<Vente>
    fun findByClientId(clientId: Long): List<Vente>
    fun findByDateBetween(debut: LocalDate, fin: LocalDate): List<Vente>
    fun findAllByOrderByDateDesc(): List<Vente>

    @Query("SELECT COALESCE(SUM(v.total), 0) FROM Vente v WHERE v.statut = 'PAYEE'")
    fun sumTotalPayees(): BigDecimal

    @Query("SELECT COUNT(v) FROM Vente v WHERE v.statut = :statut")
    fun countByStatut(statut: StatutVente): Long
}