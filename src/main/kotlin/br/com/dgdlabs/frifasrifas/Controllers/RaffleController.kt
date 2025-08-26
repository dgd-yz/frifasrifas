package br.com.dgdlabs.frifasrifas.Controllers

import br.com.dgdlabs.frifasrifas.Services.RaffleService
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/raffles")
class RaffleController(
    private val raffleService: RaffleService
) {

//    @PostMapping
//    fun createRaffle(@RequestBody request: RaffleCreateRequest): ResponseEntity<RaffleResponse> {
//        val response = raffleService.create(request)
//        return ResponseEntity.status(HttpStatus.CREATED).body(response)
//    }
//
//    @GetMapping("/aprovadas")
//    fun listarAprovadas(): ResponseEntity<List<RaffleResponse>> {
//        return ResponseEntity.ok(raffleService.listApproved())
//    }
//
//    @GetMapping("/pendentes")
//    fun listarPendentes(): ResponseEntity<List<Raffle>> {
//        return ResponseEntity.ok(raffleService.listPending())
//    }
}
