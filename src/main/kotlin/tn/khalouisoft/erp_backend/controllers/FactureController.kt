package tn.khalouisoft.erp_backend.controllers

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import tn.khalouisoft.erp_backend.services.FactureService

@RestController
@RequestMapping("/api/factures")
class FactureController(private val factureService: FactureService) {

    @GetMapping
    fun findAll() = ResponseEntity.ok(factureService.findAll())

    @GetMapping("/{id}")
    fun findById(@PathVariable id: Long) = ResponseEntity.ok(factureService.findById(id))

    @GetMapping("/stats")
    fun stats() = ResponseEntity.ok(factureService.stats())

    @GetMapping("/en-retard")
    fun enRetard() = ResponseEntity.ok(factureService.findEnRetard())

    @PostMapping("/from-vente/{venteId}")
    fun createFromVente(@PathVariable venteId: Long) =
        ResponseEntity.status(HttpStatus.CREATED).body(factureService.createFromVente(venteId))

    @PatchMapping("/{id}/payer")
    fun marquerPayee(@PathVariable id: Long) =
        ResponseEntity.ok(factureService.marquerPayee(id))
}
