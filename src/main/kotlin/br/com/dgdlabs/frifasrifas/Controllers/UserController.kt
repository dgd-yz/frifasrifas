package br.com.dgdlabs.frifasrifas.Controllers

import br.com.dgdlabs.frifasrifas.Dto.RecoveryJwtTokenDto
import br.com.dgdlabs.frifasrifas.Dto.UserCreateDto
import br.com.dgdlabs.frifasrifas.Dto.UserLoginDto
import br.com.dgdlabs.frifasrifas.Services.UserService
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
class UserController(
    private val userService: UserService
) {

    @PostMapping("/register")
    fun register(
        @ModelAttribute userDto: UserCreateDto,
        @RequestParam(required = false) file: MultipartFile?
    ): ResponseEntity<Void> {
        userService.saveUser(userDto, file)
        return ResponseEntity.status(HttpStatus.CREATED).build()
    }

    @PostMapping("/login")
    fun login(@RequestBody userLoginDto: UserLoginDto): ResponseEntity<RecoveryJwtTokenDto> {
        val tokenResponse = userService.authenticateUser(userLoginDto)
        return ResponseEntity.ok(tokenResponse)
    }

    @GetMapping("/logout")
    fun logout(): String {
        return "Logout successful"
    }

}