package br.com.dgdlabs.frifasrifas.Dto

import java.util.UUID

data class RecoveryUserDto(
    val id: UUID?,
    val name: String,
    val email: String,
    val imageUrl: String?,
    val roles: List<String>?
)
