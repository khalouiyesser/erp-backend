package tn.khalouisoft.erp_backend.services

import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import tn.khalouisoft.erp_backend.dtos.categorie.CategorieRequest
import tn.khalouisoft.erp_backend.dtos.categorie.CategorieResponse
import tn.khalouisoft.erp_backend.dtos.categorie.toResponse
import tn.khalouisoft.erp_backend.entities.models.Categorie
import tn.khalouisoft.erp_backend.repository.CategorieRepository

@Service
@Transactional
class CategorieService(private val categorieRepository: CategorieRepository) {

    fun findAll(): List<CategorieResponse> = categorieRepository.findAll().map { it.toResponse() }

    fun create(request: CategorieRequest): CategorieResponse {
        if (categorieRepository.existsByNom(request.nom))
            throw RuntimeException("Catégorie déjà existante: ${request.nom}")
        return categorieRepository.save(Categorie(nom = request.nom)).toResponse()
    }

    fun update(id: Long, request: CategorieRequest): CategorieResponse {
        val cat = categorieRepository.findById(id)
            .orElseThrow { RuntimeException("Catégorie introuvable: $id") }
        cat.nom = request.nom
        return categorieRepository.save(cat).toResponse()
    }

    fun delete(id: Long) = categorieRepository.deleteById(id)
}
