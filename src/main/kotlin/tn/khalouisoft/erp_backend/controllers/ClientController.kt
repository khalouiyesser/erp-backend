package tn.khalouisoft.erp_backend.controllers

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import tn.khalouisoft.erp_backend.dtos.client.ClientRequest
import tn.khalouisoft.erp_backend.dtos.client.ClientResponse
import tn.khalouisoft.erp_backend.services.ClientService

@RestController
@RequestMapping("/api/clients")
class ClientController(private val clientService: ClientService) {

    @GetMapping
    fun findAll(@RequestParam(required = false) q: String?): ResponseEntity<List<ClientResponse>> {
        val result = if (!q.isNullOrBlank()) clientService.search(q) else clientService.findAll()
        return ResponseEntity.ok(result)
    }

    @GetMapping("/{id}")
    fun findById(@PathVariable id: Long) = ResponseEntity.ok(clientService.findById(id))

    @GetMapping("/stats")
    fun stats() = ResponseEntity.ok(clientService.stats())

    @PostMapping
    fun create(@RequestBody request: ClientRequest): ResponseEntity<ClientResponse> =
        ResponseEntity.status(HttpStatus.CREATED).body(clientService.create(request))

    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @RequestBody request: ClientRequest) =
        ResponseEntity.ok(clientService.update(id, request))

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long): ResponseEntity<Void> {
        clientService.delete(id)
        return ResponseEntity.noContent().build()
    }
}