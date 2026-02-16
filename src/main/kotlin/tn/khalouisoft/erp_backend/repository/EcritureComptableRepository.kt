package tn.khalouisoft.erp_backend.repository

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.stereotype.Repository
import tn.khalouisoft.erp_backend.entities.ennums.TypeEcriture
import tn.khalouisoft.erp_backend.entities.models.EcritureComptable
import java.math.BigDecimal
import java.time.LocalDate

@Repository
interface EcritureComptableRepository : JpaRepository<EcritureComptable, Long> {
    fun findByType(type: TypeEcriture): List<EcritureComptable>
    fun findByDateBetween(debut: LocalDate, fin: LocalDate): List<EcritureComptable>
    fun findAllByOrderByDateDesc(): List<EcritureComptable>

    @Query("SELECT COALESCE(SUM(e.debit), 0) FROM EcritureComptable e")
    fun sumTotalDebits(): BigDecimal

    @Query("SELECT COALESCE(SUM(e.credit), 0) FROM EcritureComptable e")
    fun sumTotalCredits(): BigDecimal
}