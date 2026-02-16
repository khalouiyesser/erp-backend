package tn.khalouisoft.erp_backend.services

import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import tn.khalouisoft.erp_backend.dtos.achat.AchatRequest
import tn.khalouisoft.erp_backend.dtos.achat.AchatResponse
import tn.khalouisoft.erp_backend.dtos.achat.toResponse
import tn.khalouisoft.erp_backend.entities.ennums.StatutAchat
import tn.khalouisoft.erp_backend.entities.models.Achat
import tn.khalouisoft.erp_backend.entities.models.LigneAchat
import tn.khalouisoft.erp_backend.repository.AchatRepository
import tn.khalouisoft.erp_backend.repository.FournisseurRepository
import tn.khalouisoft.erp_backend.repository.ProduitRepository
import java.math.BigDecimal
import java.math.RoundingMode

@Service
@Transactional
class AchatService(
    private val achatRepository: AchatRepository,
    private val fournisseurRepository: FournisseurRepository,
    private val produitRepository: ProduitRepository
) {
    fun findAll(): List<AchatResponse> = achatRepository.findAllByOrderByDateDesc().map { it.toResponse() }

    fun findById(id: Long): AchatResponse = achatRepository.findById(id)
        .orElseThrow { RuntimeException("Achat introuvable: $id") }.toResponse()

    fun create(request: AchatRequest): AchatResponse {
        val fournisseur = fournisseurRepository.findById(request.fournisseurId)
            .orElseThrow { RuntimeException("Fournisseur introuvable") }

        val achat = Achat(
            reference = genereReference("ACH", achatRepository.count()),
            fournisseur = fournisseur,
            date = request.date,
            statut = StatutAchat.valueOf(request.statut.uppercase())
        )

        val lignes = request.lignes.map { l ->
            val produit = produitRepository.findById(l.produitId)
                .orElseThrow { RuntimeException("Produit introuvable: ${l.produitId}") }
            LigneAchat(
                achat = achat,
                produit = produit,
                quantite = l.quantite,
                prixUnitaire = l.prixUnitaire,
                montant = l.prixUnitaire.multiply(BigDecimal(l.quantite))
            )
        }

        achat.lignes.addAll(lignes)
        achat.sousTotal = lignes.fold(java.math.BigDecimal.ZERO) { acc, l -> acc.add(l.montant) }
        achat.tva = achat.sousTotal.multiply(BigDecimal("0.20")).setScale(3, RoundingMode.HALF_UP)
        achat.total = achat.sousTotal.add(achat.tva)

        return achatRepository.save(achat).toResponse()
    }

    fun updateStatut(id: Long, statut: String): AchatResponse {
        val achat = achatRepository.findById(id).orElseThrow { RuntimeException("Achat introuvable: $id") }
        val newStatut = StatutAchat.valueOf(statut.uppercase())

        // Si réception, mettre à jour le stock
        if (newStatut == StatutAchat.RECU && achat.statut != StatutAchat.RECU) {
            achat.lignes.forEach { ligne ->
                ligne.produit?.let { produit ->
                    produit.stock += ligne.quantite
                    produitRepository.save(produit)
                }
            }
        }

        achat.statut = newStatut
        return achatRepository.save(achat).toResponse()
    }

    fun delete(id: Long) = achatRepository.deleteById(id)
}


private fun genereReference(prefix: String, count: Long): String =
    "$prefix-${String.format("%03d", count + 1)}"
