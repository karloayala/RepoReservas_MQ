package pe.edu.ucos.demoreserva.service;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import pe.edu.ucos.demoreserva.dto.ReservaCorporativaDTO;

@Service
public class ReservaProducer {

    private final RabbitTemplate rabbitTemplate;

    @Value("${app.rabbitmq.exchange}")
    private String exchange;

    @Value("${app.rabbitmq.routing-key}")
    private String routingKey;

    public ReservaProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void enviarReserva(ReservaCorporativaDTO reserva) {
        rabbitTemplate.convertAndSend(exchange, routingKey, reserva);
        System.out.println("[PRODUCTOR] Enviada reserva de: " + reserva.getEmpresaSolicitante());
    }
}