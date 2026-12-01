package br.com.dgdlabs.frifasrifas.Controllers

import br.com.dgdlabs.frifasrifas.Dto.RaffleCreateRequestDto
import br.com.dgdlabs.frifasrifas.Dto.RaffleResponseDto
import br.com.dgdlabs.frifasrifas.Dto.RaffleUpdateRequestDto
import br.com.dgdlabs.frifasrifas.Models.RaffleStatus
import br.com.dgdlabs.frifasrifas.Services.RaffleService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.domain.Sort
import org.springframework.data.web.PageableDefault
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.util.UriComponentsBuilder
import java.util.UUID

@RestController
@RequestMapping("/raffles")
@Tag(name = "Rifas", description = "CRUD completo de rifas com paginação, filtro, cache e controle de acesso")
class RaffleController(
    private val raffleService: RaffleService
) {

    @GetMapping
    @Operation(summary = "Listar rifas paginadas", description = "Suporta filtro opcional por título e status, com paginação e Spring Cache.")
    fun list(
        @RequestParam(required = false) title: String?,
        @RequestParam(required = false) status: RaffleStatus?,
        @PageableDefault(size = 10, sort = ["createdAt"], direction = Sort.Direction.DESC) pageable: Pageable
    ): ResponseEntity<Page<RaffleResponseDto>> {
        return ResponseEntity.ok(raffleService.list(title, status, pageable))
    }

    @GetMapping("/{id}")
    fun findById(@PathVariable id: UUID): ResponseEntity<RaffleResponseDto> {
        return ResponseEntity.ok(raffleService.findById(id))
    }

    @PostMapping
    fun create(
        @Valid @RequestBody request: RaffleCreateRequestDto,
        uriBuilder: UriComponentsBuilder
    ): ResponseEntity<RaffleResponseDto> {
        val response = raffleService.create(request)
        val uri = uriBuilder.path("/raffles/{id}").buildAndExpand(response.id).toUri()
        return ResponseEntity.created(uri).body(response)
    }

    @PutMapping("/{id}")
    fun update(
        @PathVariable id: UUID,
        @Valid @RequestBody request: RaffleUpdateRequestDto
    ): ResponseEntity<RaffleResponseDto> {
        return ResponseEntity.ok(raffleService.update(id, request))
    }

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: UUID): ResponseEntity<Void> {
        raffleService.delete(id)
        return ResponseEntity.noContent().build()
    }
}
