package br.com.dgdlabs.frifasrifas.Util

import org.springframework.web.multipart.MultipartFile
import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.Paths
import java.text.Normalizer
import java.time.LocalDateTime

class FileUtil {

    private var UPLOAD_DIRECTORY = System.getProperty("user.dir") + "/uploads"

    companion object Factory {
        fun create(): FileUtil = FileUtil()
    }

    fun saveFile(file: MultipartFile): String {
        // Verifica se o diretório existe, se não, cria o diretório
        val uploadPath: Path = Paths.get(UPLOAD_DIRECTORY)
        if (Files.notExists(uploadPath)) {
            Files.createDirectories(uploadPath)
        }

        // Formata o nome do arquivo para evitar problemas com caracteres especiais
        var fileName = "${LocalDateTime.now().toString().replace(":", "-")}${file.originalFilename}"

        // Substitui espaços por traços e remove caracteres especiais
        fileName = normalizeFileName(fileName)

        val fileNameAndPath = uploadPath.resolve(fileName)

        // Escreve o arquivo no diretório
        Files.write(fileNameAndPath, file.bytes)

        println("Upload de imagem: $fileName")
        return "/uploads/$fileName"
    }

    // Função para normalizar o nome do arquivo, removendo caracteres especiais e substituindo espaços por traços
    private fun normalizeFileName(fileName: String): String {
        // Normaliza para remover acentos
        val normalizedFileName = Normalizer.normalize(fileName, Normalizer.Form.NFD)
            .replace("\\p{InCombiningDiacriticalMarks}".toRegex(), "")

        // Substitui espaços por traços e remove outros caracteres especiais
        return normalizedFileName.replace(" ", "-")
            .replace("[^a-zA-Z0-9.-]".toRegex(), "") // Remove tudo exceto letras, números, traços e pontos
    }
}