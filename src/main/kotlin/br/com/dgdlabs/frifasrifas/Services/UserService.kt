package br.com.dgdlabs.frifasrifas.Services

import br.com.dgdlabs.frifasrifas.Dto.RecoveryJwtTokenDto
import br.com.dgdlabs.frifasrifas.Dto.UserCreateDto
import br.com.dgdlabs.frifasrifas.Dto.UserLoginDto
import br.com.dgdlabs.frifasrifas.Mapper.RecoveryUserDtoMapper
import br.com.dgdlabs.frifasrifas.Models.User
import br.com.dgdlabs.frifasrifas.Repository.RoleRepository
import br.com.dgdlabs.frifasrifas.Repository.UserRepository
import br.com.dgdlabs.frifasrifas.Security.authentication.JwtTokenService
import br.com.dgdlabs.frifasrifas.Security.userdetails.UserDetailsImpl
import br.com.dgdlabs.frifasrifas.Util.FileUtil
import com.auth0.jwt.exceptions.JWTVerificationException
import jakarta.servlet.http.HttpServletRequest
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.security.core.userdetails.UsernameNotFoundException
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import org.springframework.web.multipart.MultipartFile

@Service
class UserService(
    private val userRepository: UserRepository,
    private val roleRepository: RoleRepository,
    private val recoveryUserDtoMapper: RecoveryUserDtoMapper,
    private val passwordEncoder: PasswordEncoder
) {

    @Autowired
    private lateinit var authenticationManager: AuthenticationManager

    @Autowired
    private lateinit var jwtTokenService: JwtTokenService

    private val horaExpiracaoToken = 60 * 20
    private val horaExpiracaoRefreshToken = 30 * 24 * 60 * 60

    // Autentica o usuário e retorna tokens e dados do usuário
    fun authenticateUser(userLoginDto: UserLoginDto): RecoveryJwtTokenDto {
        val authenticationToken = UsernamePasswordAuthenticationToken(userLoginDto.email, userLoginDto.password)
        val authentication = authenticationManager.authenticate(authenticationToken)
        val userDetails = authentication.principal as UserDetailsImpl

        val user = userRepository.findByEmail(userDetails.username)
            ?: throw UsernameNotFoundException("Usuário não encontrado")

        val recoveryUserDto = recoveryUserDtoMapper.map(user)

        return RecoveryJwtTokenDto(
            token = jwtTokenService.generateToken(userDetails, horaExpiracaoToken),
            refreshToken = jwtTokenService.generateToken(userDetails, horaExpiracaoRefreshToken),
            user = recoveryUserDto
        )
    }

    // Gera novos tokens a partir do refresh token
    fun obterRefreshToken(request: HttpServletRequest): RecoveryJwtTokenDto {
        val token = recoveryToken(request)
        val subject = jwtTokenService.getSubjectFromToken(token ?: throw JWTVerificationException("Token ausente"))

        val user = userRepository.findByEmail(subject)
            ?: throw JWTVerificationException("Refresh Token inválido ou expirado.")

        val userDetails = UserDetailsImpl(user)
        val authentication = UsernamePasswordAuthenticationToken(userDetails.username, null, userDetails.authorities)
        SecurityContextHolder.getContext().authentication = authentication

        return RecoveryJwtTokenDto(
            token = jwtTokenService.generateToken(userDetails, horaExpiracaoToken),
            refreshToken = jwtTokenService.generateToken(userDetails, horaExpiracaoRefreshToken)
        )
    }

    // Extrai o token JWT do header Authorization
    private fun recoveryToken(request: HttpServletRequest): String? {
        val authorizationHeader = request.getHeader("Authorization")
        return authorizationHeader?.replace("Bearer ", "")
    }

    // Retorna o usuário autenticado
    fun getCurrentUser(): User {
        val authentication = SecurityContextHolder.getContext().authentication
        if (authentication == null || authentication.principal !is String) {
            throw UsernameNotFoundException("Usuário não autenticado")
        }
        val email = authentication.principal as String
        return getUserByEmail(email)
    }

    // Busca usuário pelo email
    fun getUserByEmail(email: String): User {
        return userRepository.findByEmail(email)
            ?: throw UsernameNotFoundException("Usuário não encontrado")
    }

    // Salva novo usuário, processando upload de imagem se fornecido
    fun saveUser(userDto: UserCreateDto, file: MultipartFile?) {
        val role = roleRepository.findByName("ROLE_USER")
            ?: throw IllegalStateException("Perfil ROLE_USER não encontrado no banco de dados")
        var imageUrlfile: String? = null
        if (file != null && !file.isEmpty) {
            val fileUtil = FileUtil.create()
            imageUrlfile = fileUtil.saveFile(file)
        }
        val user = User(
            name = userDto.name,
            email = userDto.email,
            password = passwordEncoder.encode(userDto.password),
            imageUrl = imageUrlfile,
            roles = mutableListOf(role)
        )
        userRepository.save(user)
    }
}