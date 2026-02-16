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
import tn.khalouisoft.erp_backend.dtos.conge.CongeRequest
import tn.khalouisoft.erp_backend.services.CongeService

@RestController
@RequestMapping("/api/conges")
class CongeController(private val congeService: CongeService) {

    @GetMapping
    fun findAll() = ResponseEntity.ok(congeService.findAll())

    @PostMapping
    fun create(@RequestBody request: CongeRequest) =
        ResponseEntity.status(HttpStatus.CREATED).body(congeService.create(request))

    @PatchMapping("/{id}/statut")
    fun updateStatut(@PathVariable id: Long, @RequestParam statut: String) =
        ResponseEntity.ok(congeService.updateStatut(id, statut))

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long): ResponseEntity<Void> {
        congeService.delete(id)
        return ResponseEntity.noContent().build()
    }
}