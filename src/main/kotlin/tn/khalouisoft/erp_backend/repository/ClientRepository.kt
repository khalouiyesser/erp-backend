package tn.khalouisoft.erp_backend.repository

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import tn.khalouisoft.erp_backend.entities.ennums.StatutClient
import tn.khalouisoft.erp_backend.entities.models.Client

@Repository
interface ClientRepository : JpaRepository<Client, Long> {
    fun findByStatut(statut: StatutClient): List<Client>
    fun findByNomContainingIgnoreCaseOrEmailContainingIgnoreCase(nom: String, email: String): List<Client>
    fun countByStatut(statut: StatutClient): Long
}