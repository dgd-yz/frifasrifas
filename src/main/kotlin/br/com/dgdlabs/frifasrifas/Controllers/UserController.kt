package br.com.dgdlabs.frifasrifas.Controllers

import br.com.dgdlabs.frifasrifas.Dto.RecoveryJwtTokenDto
import br.com.dgdlabs.frifasrifas.Dto.UserCreateDto
import br.com.dgdlabs.frifasrifas.Dto.UserLoginDto
import br.com.dgdlabs.frifasrifas.Services.UserService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.ModelAttribute
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.multipart.MultipartFile


@RestController
@Tag(name = "Autenticação e Usuários", description = "Cadastro de usuários e login com geração de token JWT")
class UserController(
    private val userService: UserService
) {

    @PostMapping("/register")
    @Operation(summary = "Cadastrar novo usuário")
    fun register(
        @ModelAttribute userDto: UserCreateDto,
        @RequestParam(required = false) file: MultipartFile?
    ): ResponseEntity<Void> {
        userService.saveUser(userDto, file)
        return ResponseEntity.status(HttpStatus.CREATED).build()
    }

    @PostMapping("/login")
    @Operation(summary = "Autenticar usuário", description = "Valida e-mail e senha (BCrypt) e retorna o token JWT.")
    fun login(@RequestBody userLoginDto: UserLoginDto): ResponseEntity<RecoveryJwtTokenDto> {
        val tokenResponse = userService.authenticateUser(userLoginDto)
        return ResponseEntity.ok(tokenResponse)
    }

    @GetMapping("/logout")
    fun logout(): String {
        return "Logout successful"
    }

}