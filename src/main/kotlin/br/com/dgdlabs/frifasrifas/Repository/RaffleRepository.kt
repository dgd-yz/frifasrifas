package br.com.dgdlabs.frifasrifas.Repository

import br.com.dgdlabs.frifasrifas.Models.Raffle
import br.com.dgdlabs.frifasrifas.Models.RaffleStatus
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import java.util.UUID

interface RaffleRepository : JpaRepository<Raffle, UUID> {
    fun findByStatus(status: RaffleStatus): List<Raffle>

    @Query(
        """
        SELECT r FROM Raffle r
        JOIN FETCH r.creator
        WHERE (:title IS NULL OR LOWER(r.title) LIKE LOWER(CONCAT('%', :title, '%')))
          AND (:status IS NULL OR r.status = :status)
        """,
        countQuery = """
        SELECT COUNT(r) FROM Raffle r
        WHERE (:title IS NULL OR LOWER(r.title) LIKE LOWER(CONCAT('%', :title, '%')))
          AND (:status IS NULL OR r.status = :status)
        """
    )
    fun search(
        @Param("title") title: String?,
        @Param("status") status: RaffleStatus?,
        pageable: Pageable
    ): Page<Raffle>
}
