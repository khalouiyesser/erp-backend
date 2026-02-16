package tn.khalouisoft.erp_backend.repository

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.stereotype.Repository
import tn.khalouisoft.erp_backend.entities.ennums.StatutFacture
import tn.khalouisoft.erp_backend.entities.models.Facture
import java.math.BigDecimal
import java.time.LocalDate

@Repository
interface FactureRepository : JpaRepository<Facture, Long> {
    fun findByStatut(statut: StatutFacture): List<Facture>
    fun findByClientId(clientId: Long): List<Facture>
    fun findAllByOrderByDateEmissionDesc(): List<Facture>

    @Query("SELECT COALESCE(SUM(f.montantTTC), 0) FROM Facture f WHERE f.statut = 'PAYEE'")
    fun sumMontantPayees(): BigDecimal

    @Query("SELECT COALESCE(SUM(f.montantTTC), 0) FROM Facture f WHERE f.statut = 'EN_ATTENTE'")
    fun sumMontantEnAttente(): BigDecimal

    fun findByDateEcheanceBeforeAndStatut(date: LocalDate, statut: StatutFacture): List<Facture>
    fun findByDateEcheanceBeforeAndStatutNot(date: LocalDate, statut: StatutFacture): List<Facture>

}