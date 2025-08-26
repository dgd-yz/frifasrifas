package br.com.dgdlabs.frifasrifas.Services

import org.springframework.core.io.Resource
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RestController
import java.io.IOException
import org.springframework.core.io.UrlResource
import org.springframework.http.HttpHeaders
import org.springframework.http.MediaType
import org.springframework.http.ResponseEntity
import java.awt.PageAttributes
import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.Paths

@RestController
class ImageRestService {

    private val UPLOAD_DIRECTORY = System.getProperty("user.dir") + "/uploads"

    @GetMapping(value = ["/uploads/{imageName}"])
    fun downloadImage(@PathVariable imageName: String): ResponseEntity<Resource> {
        try {
            // Caminho completo para o arquivo
            val filePath: Path = Paths.get(UPLOAD_DIRECTORY).resolve(imageName).normalize()
            val resource: Resource = UrlResource(filePath.toUri())

            // Verifica se o arquivo existe e é legível
            if (resource.exists() && resource.isReadable) {
                val contentType = Files.probeContentType(filePath) ?: MediaType.APPLICATION_OCTET_STREAM_VALUE

                return ResponseEntity.ok()
                    .contentType(MediaType.parseMediaType(contentType))
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + resource.filename + "\"")
                    .body(resource)
            } else {
                return ResponseEntity.notFound().build()
            }
        } catch (ex: IOException) {
            return ResponseEntity.internalServerError().build()
        }
    }
}