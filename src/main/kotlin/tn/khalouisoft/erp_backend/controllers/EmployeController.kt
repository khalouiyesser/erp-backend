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
import tn.khalouisoft.erp_backend.dtos.employee.EmployeRequest
import tn.khalouisoft.erp_backend.services.EmployeService

@RestController
@RequestMapping("/api/employes")
class EmployeController(private val employeService: EmployeService) {

    @GetMapping
    fun findAll() = ResponseEntity.ok(employeService.findAll())

    @GetMapping("/{id}")
    fun findById(@PathVariable id: Long) = ResponseEntity.ok(employeService.findById(id))

    @GetMapping("/stats")
    fun stats() = ResponseEntity.ok(employeService.stats())

    @PostMapping
    fun create(@RequestBody request: EmployeRequest) =
        ResponseEntity.status(HttpStatus.CREATED).body(employeService.create(request))

    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @RequestBody request: EmployeRequest) =
        ResponseEntity.ok(employeService.update(id, request))

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long): ResponseEntity<Void> {
        employeService.delete(id)
        return ResponseEntity.noContent().build()
    }
}
