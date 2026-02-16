package tn.khalouisoft.erp_backend.services

import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import tn.khalouisoft.erp_backend.dtos.conge.CongeRequest
import tn.khalouisoft.erp_backend.dtos.conge.CongeResponse
import tn.khalouisoft.erp_backend.dtos.conge.toResponse
import tn.khalouisoft.erp_backend.entities.ennums.StatutConge
import tn.khalouisoft.erp_backend.entities.ennums.StatutEmploye
import tn.khalouisoft.erp_backend.entities.models.Conge
import tn.khalouisoft.erp_backend.repository.CongeRepository
import tn.khalouisoft.erp_backend.repository.EmployeRepository

@Service
@Transactional
class CongeService(
    private val congeRepository: CongeRepository,
    private val employeRepository: EmployeRepository
) {
    fun findAll(): List<CongeResponse> = congeRepository.findAllByOrderByDateDebutDesc().map { it.toResponse() }

    fun create(request: CongeRequest): CongeResponse {
        val employe = employeRepository.findById(request.employeId)
            .orElseThrow { RuntimeException("Employé introuvable") }
        val conge = Conge(
            employe = employe, type = request.type,
            dateDebut = request.dateDebut, dateFin = request.dateFin, jours = request.jours
        )
        return congeRepository.save(conge).toResponse()
    }

    fun updateStatut(id: Long, statut: String): CongeResponse {
        val conge = congeRepository.findById(id).orElseThrow { RuntimeException("Congé introuvable: $id") }
        conge.statut = StatutConge.valueOf(statut.uppercase())

        // Si approuvé, mettre le statut employé à CONGE
        if (conge.statut == StatutConge.APPROUVE) {
            conge.employe?.statut = StatutEmploye.CONGE
            conge.employe?.let { employeRepository.save(it) }
        }

        return congeRepository.save(conge).toResponse()
    }

    fun delete(id: Long) = congeRepository.deleteById(id)
}