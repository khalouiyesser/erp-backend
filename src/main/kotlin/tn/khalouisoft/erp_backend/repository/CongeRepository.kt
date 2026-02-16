package tn.khalouisoft.erp_backend.repository

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import tn.khalouisoft.erp_backend.entities.ennums.StatutConge
import tn.khalouisoft.erp_backend.entities.models.Conge

@Repository
interface CongeRepository : JpaRepository<Conge, Long> {
    fun findByEmployeId(employeId: Long): List<Conge>
    fun findByStatut(statut: StatutConge): List<Conge>
    fun findAllByOrderByDateDebutDesc(): List<Conge>
}