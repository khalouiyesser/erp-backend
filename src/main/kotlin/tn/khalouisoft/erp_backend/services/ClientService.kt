package tn.khalouisoft.erp_backend.services

import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import tn.khalouisoft.erp_backend.dtos.client.ClientRequest
import tn.khalouisoft.erp_backend.dtos.client.ClientResponse
import tn.khalouisoft.erp_backend.dtos.client.toResponse
import tn.khalouisoft.erp_backend.entities.ennums.StatutClient
import tn.khalouisoft.erp_backend.entities.models.Client
import tn.khalouisoft.erp_backend.repository.ClientRepository

@Service
@Transactional
class ClientService(private val clientRepository: ClientRepository) {

    fun findAll(): List<ClientResponse> = clientRepository.findAll().map { it.toResponse() }

    fun findById(id: Long): ClientResponse = clientRepository.findById(id)
        .orElseThrow { RuntimeException("Client introuvable: $id") }
        .toResponse()

    fun search(q: String): List<ClientResponse> =
        clientRepository.findByNomContainingIgnoreCaseOrEmailContainingIgnoreCase(q, q)
            .map { it.toResponse() }

    fun create(request: ClientRequest): ClientResponse {
        val client = Client(
            nom = request.nom,
            email = request.email,
            telephone = request.telephone,
            ville = request.ville,
            statut = StatutClient.valueOf(request.statut.uppercase())
        )
        return clientRepository.save(client).toResponse()
    }

    fun update(id: Long, request: ClientRequest): ClientResponse {
        val client = clientRepository.findById(id)
            .orElseThrow { RuntimeException("Client introuvable: $id") }
        client.apply {
            nom = request.nom; email = request.email
            telephone = request.telephone; ville = request.ville
            statut = StatutClient.valueOf(request.statut.uppercase())
        }
        return clientRepository.save(client).toResponse()
    }

    fun delete(id: Long) {
        if (!clientRepository.existsById(id)) throw RuntimeException("Client introuvable: $id")
        clientRepository.deleteById(id)
    }

    fun stats() = mapOf(
        "total" to clientRepository.count(),
        "actifs" to clientRepository.countByStatut(StatutClient.ACTIF),
        "inactifs" to clientRepository.countByStatut(StatutClient.INACTIF)
    )
}
