package tn.khalouisoft.erp_backend.controllers

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import tn.khalouisoft.erp_backend.dtos.charge.ChargeRequest
import tn.khalouisoft.erp_backend.services.ChargeService

@RestController
@RequestMapping("/api/charges")
class ChargeController(private val chargeService: ChargeService) {

    @GetMapping
    fun findAll() = ResponseEntity.ok(chargeService.findAll())

    @GetMapping("/stats")
    fun stats() = ResponseEntity.ok(chargeService.stats())

    @PostMapping
    fun create(@RequestBody request: ChargeRequest) =
        ResponseEntity.status(HttpStatus.CREATED).body(chargeService.create(request))

    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @RequestBody request: ChargeRequest) =
        ResponseEntity.ok(chargeService.update(id, request))

    @PatchMapping("/{id}/payer")
    fun marquerPayee(@PathVariable id: Long) =
        ResponseEntity.ok(chargeService.marquerPayee(id))

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long): ResponseEntity<Void> {
        chargeService.delete(id)
        return ResponseEntity.noContent().build()
    }
}
