package tn.khalouisoft.erp_backend.services

import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import tn.khalouisoft.erp_backend.dtos.stock.MouvementRequest
import tn.khalouisoft.erp_backend.dtos.stock.MouvementResponse
import tn.khalouisoft.erp_backend.dtos.stock.toResponse
import tn.khalouisoft.erp_backend.entities.ennums.TypeMouvement
import tn.khalouisoft.erp_backend.entities.models.MouvementStock
import tn.khalouisoft.erp_backend.repository.MouvementStockRepository
import tn.khalouisoft.erp_backend.repository.ProduitRepository

@Service
@Transactional
class StockService(
    private val mouvementRepository: MouvementStockRepository,
    private val produitRepository: ProduitRepository
) {
    fun findAll(): List<MouvementResponse> = mouvementRepository.findAllByOrderByDateDesc().map { it.toResponse() }

    fun findByProduit(produitId: Long): List<MouvementResponse> =
        mouvementRepository.findByProduitId(produitId).map { it.toResponse() }

    fun create(request: MouvementRequest): MouvementResponse {
        val produit = produitRepository.findById(request.produitId)
            .orElseThrow { RuntimeException("Produit introuvable: ${request.produitId}") }

        val type = TypeMouvement.valueOf(request.type.uppercase())

        // Mise à jour du stock
        produit.stock = when (type) {
            TypeMouvement.ENTREE -> produit.stock + request.quantite
            TypeMouvement.SORTIE -> {
                if (produit.stock < request.quantite)
                    throw RuntimeException("Stock insuffisant: disponible=${produit.stock}, demandé=${request.quantite}")
                produit.stock - request.quantite
            }
        }
        produitRepository.save(produit)

        val mouvement = MouvementStock(
            produit = produit,
            type = type,
            quantite = request.quantite,
            reference = request.reference,
            motif = request.motif
        )
        return mouvementRepository.save(mouvement).toResponse()
    }
}