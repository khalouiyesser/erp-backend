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
import org.springframework.web.bind.annotation.RestController
import tn.khalouisoft.erp_backend.dtos.fournisseur.FournisseurRequest
import tn.khalouisoft.erp_backend.services.FournisseurService

@RestController
@RequestMapping("/api/fournisseurs")
class FournisseurController(private val fournisseurService: FournisseurService) {

    @GetMapping
    fun findAll() = ResponseEntity.ok(fournisseurService.findAll())

    @PostMapping
    fun create(@RequestBody request: FournisseurRequest) =
        ResponseEntity.status(HttpStatus.CREATED).body(fournisseurService.create(request))

    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @RequestBody request: FournisseurRequest) =
        ResponseEntity.ok(fournisseurService.update(id, request))

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long): ResponseEntity<Void> {
        fournisseurService.delete(id)
        return ResponseEntity.noContent().build()
    }
}
