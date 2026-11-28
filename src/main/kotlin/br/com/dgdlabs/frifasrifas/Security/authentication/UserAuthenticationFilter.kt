package br.com.dgdlabs.frifasrifas.Security.authentication

import br.com.dgdlabs.frifasrifas.Repository.UserRepository
import br.com.dgdlabs.frifasrifas.Security.userdetails.UserDetailsImpl
import jakarta.servlet.FilterChain
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.stereotype.Component
import org.springframework.web.filter.OncePerRequestFilter

@Component
class UserAuthenticationFilter : OncePerRequestFilter() {

    @Autowired
    private lateinit var jwtTokenService: JwtTokenService

    @Autowired
    private lateinit var userRepository: UserRepository

    override fun doFilterInternal(
        request: HttpServletRequest,
        response: HttpServletResponse,
        filterChain: FilterChain
    ) {
        val token = recoveryToken(request)

        if (token != null) {
            try {
                val subject = jwtTokenService.getSubjectFromToken(token)
                val user = userRepository.findByEmail(subject)

                if (user != null) {
                    val userDetails = UserDetailsImpl(user)
                    // Cria um objeto de autenticação do Spring Security
                    val authentication = UsernamePasswordAuthenticationToken(
                        userDetails.username,
                        null,
                        userDetails.authorities
                    )
                    SecurityContextHolder.getContext().authentication = authentication
                }
            } catch (e: Exception) {
                SecurityContextHolder.clearContext()
                response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Token inválido ou expirado: ${e.message}")
                return
            }
        }

        filterChain.doFilter(request, response)
    }

    private fun recoveryToken(request: HttpServletRequest): String? {
        val authorizationHeader = request.getHeader("Authorization")
        if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) {
            return authorizationHeader.removePrefix("Bearer ").trim()
        }
        return null
    }
}
