package br.com.dgdlabs.frifasrifas.Dto

data class RecoveryJwtTokenDto(
    val token: String,
    val refreshToken: String,
    val user: RecoveryUserDto? = null
)