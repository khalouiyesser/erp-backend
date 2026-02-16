package tn.khalouisoft.erp_backend.controllers

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import tn.khalouisoft.erp_backend.dtos.stock.MouvementRequest
import tn.khalouisoft.erp_backend.services.StockService

@RestController
@RequestMapping("/api/stock")
class StockController(private val stockService: StockService) {

    @GetMapping("/mouvements")
    fun findAll() = ResponseEntity.ok(stockService.findAll())

    @GetMapping("/mouvements/produit/{produitId}")
    fun findByProduit(@PathVariable produitId: Long) =
        ResponseEntity.ok(stockService.findByProduit(produitId))

    @PostMapping("/mouvements")
    fun create(@RequestBody request: MouvementRequest) =
        ResponseEntity.status(HttpStatus.CREATED).body(stockService.create(request))
}
