package tn.khalouisoft.erp_backend.services

import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import tn.khalouisoft.erp_backend.dtos.employee.EmployeRequest
import tn.khalouisoft.erp_backend.dtos.employee.EmployeResponse
import tn.khalouisoft.erp_backend.dtos.employee.toResponse
import tn.khalouisoft.erp_backend.entities.ennums.StatutEmploye
import tn.khalouisoft.erp_backend.entities.models.Employe
import tn.khalouisoft.erp_backend.repository.EmployeRepository

@Service
@Transactional
class EmployeService(private val employeRepository: EmployeRepository) {

    fun findAll(): List<EmployeResponse> = employeRepository.findAll().map { it.toResponse() }

    fun findById(id: Long): EmployeResponse = employeRepository.findById(id)
        .orElseThrow { RuntimeException("Employé introuvable: $id") }.toResponse()

    fun create(request: EmployeRequest): EmployeResponse {
        if (employeRepository.existsByMatricule(request.matricule))
            throw RuntimeException("Matricule déjà utilisé: ${request.matricule}")
        val employe = Employe(
            matricule = request.matricule, nom = request.nom,
            poste = request.poste, departement = request.departement,
            salaire = request.salaire, dateEmbauche = request.dateEmbauche,
            email = request.email, telephone = request.telephone,
            statut = StatutEmploye.valueOf(request.statut.uppercase())
        )
        return employeRepository.save(employe).toResponse()
    }

    fun update(id: Long, request: EmployeRequest): EmployeResponse {
        val employe = employeRepository.findById(id)
            .orElseThrow { RuntimeException("Employé introuvable: $id") }
        employe.apply {
            nom = request.nom; poste = request.poste
            departement = request.departement; salaire = request.salaire
            dateEmbauche = request.dateEmbauche; email = request.email
            telephone = request.telephone
            statut = StatutEmploye.valueOf(request.statut.uppercase())
        }
        return employeRepository.save(employe).toResponse()
    }

    fun delete(id: Long) = employeRepository.deleteById(id)

    fun stats() = mapOf(
        "total" to employeRepository.count(),
        "actifs" to employeRepository.findByStatut(StatutEmploye.ACTIF).size,
        "enConge" to employeRepository.findByStatut(StatutEmploye.CONGE).size,
        "masseSalariale" to employeRepository.sumMasseSalariale()
    )
}