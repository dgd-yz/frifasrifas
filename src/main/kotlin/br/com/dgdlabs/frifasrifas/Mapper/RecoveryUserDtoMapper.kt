package br.com.dgdlabs.frifasrifas.Mapper

import br.com.dgdlabs.frifasrifas.Dto.RecoveryUserDto
import br.com.dgdlabs.frifasrifas.Models.User
import org.springframework.stereotype.Component

@Component
class RecoveryUserDtoMapper: Mapper<User, RecoveryUserDto> {

    override fun map(t: User): RecoveryUserDto {

        return RecoveryUserDto(
            id = t.id,
            name = t.name,
            email = t.email,
            imageUrl = t.imageUrl,
            roles = t.roles?.map { it.name }
        )
    }
}