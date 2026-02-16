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
import tn.khalouisoft.erp_backend.dtos.achat.AchatRequest
import tn.khalouisoft.erp_backend.services.AchatService

@RestController
@RequestMapping("/api/achats")
class AchatController(private val achatService: AchatService) {

    @GetMapping
    fun findAll() = ResponseEntity.ok(achatService.findAll())

    @GetMapping("/{id}")
    fun findById(@PathVariable id: Long) = ResponseEntity.ok(achatService.findById(id))

    @PostMapping
    fun create(@RequestBody request: AchatRequest) =
        ResponseEntity.status(HttpStatus.CREATED).body(achatService.create(request))

    @PatchMapping("/{id}/statut")
    fun updateStatut(@PathVariable id: Long, @RequestParam statut: String) =
        ResponseEntity.ok(achatService.updateStatut(id, statut))

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long): ResponseEntity<Void> {
        achatService.delete(id)
        return ResponseEntity.noContent().build()
    }
}