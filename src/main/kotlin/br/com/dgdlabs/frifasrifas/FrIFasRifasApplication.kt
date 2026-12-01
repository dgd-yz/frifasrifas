package br.com.dgdlabs.frifasrifas

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.cache.annotation.EnableCaching

@SpringBootApplication
@EnableCaching
class FrIFasRifasApplication

fun main(args: Array<String>) {
	runApplication<FrIFasRifasApplication>(*args)
}
