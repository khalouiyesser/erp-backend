package tn.khalouisoft.erp_backend.repository

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.stereotype.Repository
import tn.khalouisoft.erp_backend.entities.ennums.StatutEmploye
import tn.khalouisoft.erp_backend.entities.models.Employe
import java.math.BigDecimal
import java.util.Optional

@Repository
interface EmployeRepository : JpaRepository<Employe, Long> {
    fun findByStatut(statut: StatutEmploye): List<Employe>
    fun findByDepartement(departement: String): List<Employe>
    fun findByMatricule(matricule: String): Optional<Employe>
    fun existsByMatricule(matricule: String): Boolean

    @Query("SELECT COALESCE(SUM(e.salaire), 0) FROM Employe e WHERE e.statut = 'ACTIF'")
    fun sumMasseSalariale(): BigDecimal
}