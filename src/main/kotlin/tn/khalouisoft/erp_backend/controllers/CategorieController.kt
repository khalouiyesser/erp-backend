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
import tn.khalouisoft.erp_backend.dtos.categorie.CategorieRequest
import tn.khalouisoft.erp_backend.services.CategorieService

@RestController
@RequestMapping("/api/categories")
class CategorieController(private val categorieService: CategorieService) {

    @GetMapping
    fun findAll() = ResponseEntity.ok(categorieService.findAll())

    @PostMapping
    fun create(@RequestBody request: CategorieRequest) =
        ResponseEntity.status(HttpStatus.CREATED).body(categorieService.create(request))

    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @RequestBody request: CategorieRequest) =
        ResponseEntity.ok(categorieService.update(id, request))

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long): ResponseEntity<Void> {
        categorieService.delete(id)
        return ResponseEntity.noContent().build()
    }
}
