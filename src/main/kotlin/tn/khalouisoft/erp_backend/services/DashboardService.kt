package tn.khalouisoft.erp_backend.services

import org.springframework.stereotype.Service
import tn.khalouisoft.erp_backend.dtos.dashboard.DashboardResponse
import tn.khalouisoft.erp_backend.repository.ClientRepository
import tn.khalouisoft.erp_backend.repository.EcritureComptableRepository
import tn.khalouisoft.erp_backend.repository.EmployeRepository
import tn.khalouisoft.erp_backend.repository.FactureRepository
import tn.khalouisoft.erp_backend.repository.ProduitRepository
import tn.khalouisoft.erp_backend.repository.VenteRepository


@Service
class DashboardService(
    private val clientRepository: ClientRepository,
    private val produitRepository: ProduitRepository,
    private val venteRepository: VenteRepository,
    private val factureRepository: FactureRepository,
    private val employeRepository: EmployeRepository,
    private val ecritureRepository: EcritureComptableRepository
) {
    fun getStats(): DashboardResponse {
        val totalDebits = ecritureRepository.sumTotalDebits()
        val totalCredits = ecritureRepository.sumTotalCredits()
        return DashboardResponse(
            chiffreAffaires = venteRepository.sumTotalPayees(),
            totalClients = clientRepository.count(),
            totalVentes = venteRepository.count(),
            totalProduits = produitRepository.count(),
            stockAlerte = produitRepository.findProduitsStockBas().size,
            facturesEnAttente = factureRepository.sumMontantEnAttente(),
            masseSalariale = employeRepository.sumMasseSalariale(),
            totalDebits = totalDebits,
            totalCredits = totalCredits,
            resultat = totalCredits.subtract(totalDebits)
        )
    }
}