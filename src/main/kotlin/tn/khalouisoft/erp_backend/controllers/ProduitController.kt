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
import tn.khalouisoft.erp_backend.dtos.produit.ProduitRequest
import tn.khalouisoft.erp_backend.services.ProduitService

@RestController
@RequestMapping("/api/produits")
class ProduitController(private val produitService: ProduitService) {

    @GetMapping
    fun findAll() = ResponseEntity.ok(produitService.findAll())

    @GetMapping("/{id}")
    fun findById(@PathVariable id: Long) = ResponseEntity.ok(produitService.findById(id))

    @GetMapping("/stock-bas")
    fun stockBas() = ResponseEntity.ok(produitService.findStockBas())

    @PostMapping
    fun create(@RequestBody request: ProduitRequest) =
        ResponseEntity.status(HttpStatus.CREATED).body(produitService.create(request))

    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @RequestBody request: ProduitRequest) =
        ResponseEntity.ok(produitService.update(id, request))

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long): ResponseEntity<Void> {
        produitService.delete(id)
        return ResponseEntity.noContent().build()
    }
}
