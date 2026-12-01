package br.com.dgdlabs.frifasrifas.Dto

import br.com.dgdlabs.frifasrifas.Models.Raffle
import br.com.dgdlabs.frifasrifas.Models.RaffleStatus
import java.util.Date
import java.util.UUID

data class RaffleResponseDto(
    val id: UUID,
    val title: String,
    val description: String,
    val pointValue: Double,
    val pointQuantity: Int,
    val prizeQuantity: Int,
    val imageUrl: String?,
    val paymentLink: String,
    val contactPhone: String,
    val endDate: Date?,
    val status: RaffleStatus,
    val creatorName: String,
    val createdAt: Date
)

fun Raffle.toResponse(): RaffleResponseDto = RaffleResponseDto(
    id = this.id!!,
    title = this.title,
    description = this.description,
    pointValue = this.pointValue,
    pointQuantity = this.pointQuantity,
    prizeQuantity = this.prizeQuantity,
    imageUrl = this.imageUrl,
    paymentLink = this.paymentLink,
    contactPhone = this.contactPhone,
    endDate = this.endDate,
    status = this.status,
    creatorName = this.creator.name,
    createdAt = this.createdAt
)
