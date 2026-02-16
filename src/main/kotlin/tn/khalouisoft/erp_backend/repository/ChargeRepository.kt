package tn.khalouisoft.erp_backend.repository

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.stereotype.Repository
import tn.khalouisoft.erp_backend.entities.ennums.StatutCharge
import tn.khalouisoft.erp_backend.entities.models.Charge
import java.math.BigDecimal
import java.time.LocalDate

@Repository
interface ChargeRepository : JpaRepository<Charge, Long> {
    fun findByStatut(statut: StatutCharge): List<Charge>
    fun findByCategorie(categorie: String): List<Charge>
    fun findByDateProchaineBeforeAndStatut(date: LocalDate, statut: StatutCharge): List<Charge>



    // ✅ AJOUTÉ — utilisé par NotificationController
    fun findByDateProchaineBeforeAndStatutNot(date: LocalDate, statut: StatutCharge): List<Charge>

    @Query("SELECT COALESCE(SUM(c.montant), 0) FROM Charge c WHERE c.frequence = 'MENSUELLE'")
    fun sumChargesMensuelles(): BigDecimal
}
