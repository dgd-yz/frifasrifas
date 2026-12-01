package br.com.dgdlabs.frifasrifas.Services

import br.com.dgdlabs.frifasrifas.Dto.RaffleCreateRequestDto
import br.com.dgdlabs.frifasrifas.Dto.RaffleResponseDto
import br.com.dgdlabs.frifasrifas.Dto.RaffleUpdateRequestDto
import br.com.dgdlabs.frifasrifas.Dto.toEntity
import br.com.dgdlabs.frifasrifas.Dto.toResponse
import br.com.dgdlabs.frifasrifas.Dto.toUpdatedEntity
import br.com.dgdlabs.frifasrifas.Exception.NotFoundException
import br.com.dgdlabs.frifasrifas.Models.RaffleStatus
import br.com.dgdlabs.frifasrifas.Repository.RaffleRepository
import org.springframework.cache.annotation.CacheEvict
import org.springframework.cache.annotation.Cacheable
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.UUID

@Service
class RaffleService(
    private val raffleRepository: RaffleRepository,
    private val userService: UserService
) {

    @Cacheable(value = ["raffles"])
    @Transactional(readOnly = true)
    fun list(title: String?, status: RaffleStatus?, pageable: Pageable): Page<RaffleResponseDto> {
        val normalizedTitle = title?.takeIf { it.isNotBlank() }
        return raffleRepository.search(normalizedTitle, status, pageable)
            .map { it.toResponse() }
    }

    @Transactional(readOnly = true)
    fun findById(id: UUID): RaffleResponseDto {
        val raffle = raffleRepository.findById(id)
            .orElseThrow { NotFoundException("Rifa com ID $id não encontrada.") }
        return raffle.toResponse()
    }

    @CacheEvict(value = ["raffles"], allEntries = true)
    @Transactional
    fun create(request: RaffleCreateRequestDto): RaffleResponseDto {
        val creator = userService.getCurrentUser()
        val raffle = request.toEntity(creator)
        val saved = raffleRepository.save(raffle)
        return saved.toResponse()
    }

    @CacheEvict(value = ["raffles"], allEntries = true)
    @Transactional
    fun update(id: UUID, request: RaffleUpdateRequestDto): RaffleResponseDto {
        val existing = raffleRepository.findById(id)
            .orElseThrow { NotFoundException("Rifa com ID $id não encontrada.") }
        val updated = raffleRepository.save(request.toUpdatedEntity(existing))
        return updated.toResponse()
    }

    @CacheEvict(value = ["raffles"], allEntries = true)
    @Transactional
    fun delete(id: UUID) {
        if (!raffleRepository.existsById(id)) {
            throw NotFoundException("Rifa com ID $id não encontrada.")
        }
        raffleRepository.deleteById(id)
    }
}
