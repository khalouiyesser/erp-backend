package tn.khalouisoft.erp_backend.controllers

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import tn.khalouisoft.erp_backend.entities.models.EcritureComptable
import tn.khalouisoft.erp_backend.services.EcritureService

@RestController
@RequestMapping("/api/comptabilite")
class EcritureController(private val ecritureService: EcritureService) {

    @GetMapping
    fun findAll() = ResponseEntity.ok(ecritureService.findAll())

    @GetMapping("/stats")
    fun stats() = ResponseEntity.ok(ecritureService.stats())

    @PostMapping
    fun create(@RequestBody request: EcritureComptable) =
        ResponseEntity.status(HttpStatus.CREATED).body(ecritureService.create(request))

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long): ResponseEntity<Void> {
        ecritureService.delete(id)
        return ResponseEntity.noContent().build()
    }
}