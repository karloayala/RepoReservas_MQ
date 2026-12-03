package pe.edu.ucos.demoreserva.service;

import org.springframework.jms.core.JmsTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import pe.edu.ucos.demoreserva.dto.ReservaCorporativaDTO;

@Service
public class ReservaProducer {

    private final JmsTemplate jmsTemplate;

    @Value("${app.artemis.queue}")
    private String queue;

    public ReservaProducer(JmsTemplate jmsTemplate) {
        this.jmsTemplate = jmsTemplate;
    }

    public void enviarReserva(ReservaCorporativaDTO reserva) {
        jmsTemplate.convertAndSend(queue, reserva);
        System.out.println("[PRODUCTOR] Enviada reserva de: " + reserva.getEmpresaSolicitante());
    }
}