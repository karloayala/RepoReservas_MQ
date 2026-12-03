package pe.edu.ucos.demoreserva.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.edu.ucos.demoreserva.dto.ReservaCorporativaDTO;
import pe.edu.ucos.demoreserva.service.ReservaProducer;

@RestController
@RequestMapping("/api/reservas")
public class ReservaController {

    private final ReservaProducer reservaProducer;

    public ReservaController(ReservaProducer reservaProducer) {
        this.reservaProducer = reservaProducer;
    }

    @PostMapping("/enviar")
    public ResponseEntity<String> enviar(@RequestBody ReservaCorporativaDTO reserva) {
        reservaProducer.enviarReserva(reserva);
        return ResponseEntity.ok("Reserva enviada a la cola MQ.");
    }
}