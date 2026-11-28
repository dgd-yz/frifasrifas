package br.com.dgdlabs.frifasrifas.Models

import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.ManyToOne
import java.util.Date
import java.util.UUID
import jakarta.persistence.*
import org.hibernate.annotations.GenericGenerator
import org.hibernate.annotations.JdbcTypeCode
import org.hibernate.type.SqlTypes

@Entity
data class Raffle(
    @Id
    @GeneratedValue
    @JdbcTypeCode(SqlTypes.CHAR)
    @Column(columnDefinition = "CHAR(36)")
    val id: UUID? = null,


    val title: String,
    val description: String,
    // Valor de cada ponto na rifa em Reais
    val pointValue: Double,
    // Total de pontos dispovivél n momento
    val pointQuantity: Int,
    // Quantidade de ganhadores/premios
    val prizeQuantity: Int,
    // Imagem do premio
    val imageUrl: String?,
    // Link de pagamento, Inicialmente um link de banco cirado pelo usuario,
    // mas futuramente a ideia é que seja integrado com alguma plaforma
    val paymentLink: String,
    // Numero do telefone para o comprador enviar o comprovate de pagamento
    val contactPhone: String,

    val endDate: Date? = null,

    @Enumerated(EnumType.STRING)
    var status: RaffleStatus = RaffleStatus.PENDING,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id")
    val creator: User,

    val createdAt: Date = Date()
)

enum class RaffleStatus {
    PENDING, APPROVED, EXPIRED, FINISHED, BLOCKED
}