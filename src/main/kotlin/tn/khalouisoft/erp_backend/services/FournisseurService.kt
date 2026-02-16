package tn.khalouisoft.erp_backend.services

import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import tn.khalouisoft.erp_backend.dtos.fournisseur.FournisseurRequest
import tn.khalouisoft.erp_backend.dtos.fournisseur.FournisseurResponse
import tn.khalouisoft.erp_backend.dtos.fournisseur.toResponse
import tn.khalouisoft.erp_backend.entities.models.Fournisseur
import tn.khalouisoft.erp_backend.repository.FournisseurRepository


@Service
@Transactional
class FournisseurService(private val fournisseurRepository: FournisseurRepository) {

    fun findAll(): List<FournisseurResponse> = fournisseurRepository.findAll().map { it.toResponse() }

    fun create(request: FournisseurRequest): FournisseurResponse {
        val f =
            Fournisseur(nom = request.nom, email = request.email, telephone = request.telephone, ville = request.ville)
        return fournisseurRepository.save(f).toResponse()
    }

    fun update(id: Long, request: FournisseurRequest): FournisseurResponse {
        val f = fournisseurRepository.findById(id).orElseThrow { RuntimeException("Fournisseur introuvable: $id") }
        f.apply { nom = request.nom; email = request.email; telephone = request.telephone; ville = request.ville }
        return fournisseurRepository.save(f).toResponse()
    }

    fun delete(id: Long) = fournisseurRepository.deleteById(id)
}