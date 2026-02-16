package tn.khalouisoft.erp_backend.controllers

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import tn.khalouisoft.erp_backend.dtos.vente.VenteRequest
import tn.khalouisoft.erp_backend.services.VenteService

@RestController
@RequestMapping("/api/ventes")
class VenteController(private val venteService: VenteService) {

    @GetMapping
    fun findAll() = ResponseEntity.ok(venteService.findAll())

    @GetMapping("/{id}")
    fun findById(@PathVariable id: Long) = ResponseEntity.ok(venteService.findById(id))

    @GetMapping("/stats")
    fun stats() = ResponseEntity.ok(venteService.stats())

    @PostMapping
    fun create(@RequestBody request: VenteRequest) =
        ResponseEntity.status(HttpStatus.CREATED).body(venteService.create(request))

    @PatchMapping("/{id}/statut")
    fun updateStatut(@PathVariable id: Long, @RequestParam statut: String) =
        ResponseEntity.ok(venteService.updateStatut(id, statut))

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long): ResponseEntity<Void> {
        venteService.delete(id)
        return ResponseEntity.noContent().build()
    }
}