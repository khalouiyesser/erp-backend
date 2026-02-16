package tn.khalouisoft.erp_backend.services

import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import tn.khalouisoft.erp_backend.dtos.produit.ProduitRequest
import tn.khalouisoft.erp_backend.dtos.produit.ProduitResponse
import tn.khalouisoft.erp_backend.dtos.produit.toResponse
import tn.khalouisoft.erp_backend.entities.models.Produit
import tn.khalouisoft.erp_backend.repository.CategorieRepository
import tn.khalouisoft.erp_backend.repository.ProduitRepository

@Service
@Transactional
class ProduitService(
    private val produitRepository: ProduitRepository,
    private val categorieRepository: CategorieRepository
) {
    fun findAll(): List<ProduitResponse> = produitRepository.findAll().map { it.toResponse() }

    fun findById(id: Long): ProduitResponse = produitRepository.findById(id)
        .orElseThrow { RuntimeException("Produit introuvable: $id") }
        .toResponse()

    fun findStockBas(): List<ProduitResponse> = produitRepository.findProduitsStockBas().map { it.toResponse() }

    fun create(request: ProduitRequest): ProduitResponse {
        if (produitRepository.existsByReference(request.reference))
            throw RuntimeException("Référence déjà existante: ${request.reference}")
        val categorie = categorieRepository.findById(request.categorieId)
            .orElseThrow { RuntimeException("Catégorie introuvable") }
        val produit = Produit(
            reference = request.reference, nom = request.nom,
            categorie = categorie, prixAchat = request.prixAchat,
            prixVente = request.prixVente, stock = request.stock,
            stockMin = request.stockMin, unite = request.unite
        )
        return produitRepository.save(produit).toResponse()
    }

    fun update(id: Long, request: ProduitRequest): ProduitResponse {
        val produit = produitRepository.findById(id)
            .orElseThrow { RuntimeException("Produit introuvable: $id") }
        val categorie = categorieRepository.findById(request.categorieId)
            .orElseThrow { RuntimeException("Catégorie introuvable") }
        produit.apply {
            reference = request.reference; nom = request.nom
            this.categorie = categorie; prixAchat = request.prixAchat
            prixVente = request.prixVente; stock = request.stock
            stockMin = request.stockMin; unite = request.unite
        }
        return produitRepository.save(produit).toResponse()
    }

    fun delete(id: Long) = produitRepository.deleteById(id)
}
