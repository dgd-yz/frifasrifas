package br.com.dgdlabs.frifasrifas.Exception

import org.springframework.http.HttpStatus
import org.springframework.http.ProblemDetail
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import java.net.URI
import java.time.Instant

@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(NotFoundException::class)
    fun handleNotFound(ex: NotFoundException): ProblemDetail {
        val problem = ProblemDetail.forStatusAndDetail(
            HttpStatus.NOT_FOUND,
            ex.message ?: "Recurso não encontrado."
        )
        problem.title = "Recurso não encontrado"
        problem.type = URI.create("https://frifasrifas.com/errors/not-found")
        problem.setProperty("timestamp", Instant.now().toString())
        return problem
    }

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleValidation(ex: MethodArgumentNotValidException): ProblemDetail {
        val problem = ProblemDetail.forStatusAndDetail(
            HttpStatus.BAD_REQUEST,
            "Um ou mais campos estão inválidos. Verifique os detalhes e tente novamente."
        )
        problem.title = "Erro de validação"
        problem.type = URI.create("https://frifasrifas.com/errors/validation")
        problem.setProperty("timestamp", Instant.now().toString())

        val fieldErrors = ex.bindingResult.fieldErrors.map { error ->
            mapOf(
                "field" to error.field,
                "message" to (error.defaultMessage ?: "Valor inválido")
            )
        }
        problem.setProperty("errors", fieldErrors)
        return problem
    }
}
