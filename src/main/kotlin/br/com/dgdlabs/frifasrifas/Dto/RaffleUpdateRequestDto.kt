package br.com.dgdlabs.frifasrifas.Dto

import br.com.dgdlabs.frifasrifas.Models.Raffle
import br.com.dgdlabs.frifasrifas.Models.RaffleStatus
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Positive
import jakarta.validation.constraints.Size
import java.time.LocalDate
import java.time.ZoneOffset
import java.util.Date

data class RaffleUpdateRequestDto(
    @field:NotBlank(message = "O título é obrigatório")
    @field:Size(min = 3, max = 255, message = "O título deve ter entre 3 e 255 caracteres")
    val title: String,

    @field:NotBlank(message = "A descrição é obrigatória")
    @field:Size(min = 10, message = "A descrição deve ter pelo menos 10 caracteres")
    val description: String,

    @field:NotNull(message = "O valor do ponto é obrigatório")
    @field:Positive(message = "O valor do ponto deve ser maior que zero")
    val pointValue: Double,

    @field:NotNull(message = "A quantidade de pontos é obrigatória")
    @field:Min(value = 10, message = "A rifa deve ter no mínimo 10 pontos")
    val pointQuantity: Int,

    @field:NotNull(message = "A quantidade de prêmios é obrigatória")
    @field:Min(value = 1, message = "A rifa deve ter no mínimo 1 prêmio")
    val prizeQuantity: Int,

    val imageUrl: String? = null,

    @field:NotBlank(message = "O link de pagamento é obrigatório")
    val paymentLink: String,

    @field:NotBlank(message = "O telefone de contato é obrigatório")
    @field:Size(min = 8, max = 50, message = "O telefone deve ter entre 8 e 50 caracteres")
    val contactPhone: String,

    val endDate: LocalDate? = null,

    val status: RaffleStatus? = null
)

fun RaffleUpdateRequestDto.toUpdatedEntity(existing: Raffle): Raffle = existing.copy(
    title = this.title,
    description = this.description,
    pointValue = this.pointValue,
    pointQuantity = this.pointQuantity,
    prizeQuantity = this.prizeQuantity,
    imageUrl = this.imageUrl ?: existing.imageUrl,
    paymentLink = this.paymentLink,
    contactPhone = this.contactPhone,
    endDate = this.endDate?.atStartOfDay()?.toInstant(ZoneOffset.UTC)?.let { Date.from(it) } ?: existing.endDate,
    status = this.status ?: existing.status
)
