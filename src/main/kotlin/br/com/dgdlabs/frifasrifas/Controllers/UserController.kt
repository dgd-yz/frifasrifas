package br.com.dgdlabs.frifasrifas.Controllers

import br.com.dgdlabs.frifasrifas.Dto.UserCreateDto
import br.com.dgdlabs.frifasrifas.Services.UserService
import jakarta.servlet.http.HttpServletResponse
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.ModelAttribute
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.multipart.MultipartFile


@RestController
class UserController(
    private val httpServletResponse: HttpServletResponse,
    private val userService: UserService
) {

    @PostMapping("/register")
    fun register(@ModelAttribute userDto: UserCreateDto, @RequestParam file: MultipartFile?): ResponseEntity<Void> {

        userService.saveUser(userDto, file)

        return ResponseEntity.status(HttpStatus.CREATED).build()
    }

    @PostMapping("/login")
    fun login(): String {
        return "Login successful"
    }

    @GetMapping("/logout")
    fun logout(): String {
        return "Logout successful"
    }


}