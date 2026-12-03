package pe.edu.ucos.demoreserva.service;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;
import pe.edu.ucos.demoreserva.dto.DetalleHabitacionDTO;
import pe.edu.ucos.demoreserva.dto.ReservaCorporativaDTO;

@Service
public class ReservaConsumer {

    @RabbitListener(queues = "${app.rabbitmq.queue}")
    public void recibirReserva(ReservaCorporativaDTO reserva) {
        System.out.println("\n=== [CONSUMIDOR] RESERVA CORPORATIVA RECIBIDA ===");
        System.out.println("Empresa: " + reserva.getEmpresaSolicitante());
        System.out.println("Centro de Costos: " + reserva.getCodigoCentroCostos());
        System.out.println("Fecha Check-In: " + reserva.getFechaCheckIn());
        System.out.println("Habitaciones (" + reserva.getHabitaciones().size() + "):");

        double total = 0;
        for (DetalleHabitacionDTO h : reserva.getHabitaciones()) {
            double subtotal = h.getCantidadNoches() * h.getTarifaPorNoche();
            total += subtotal;
            System.out.printf("  - %s | %s | %d noches | $%.2f | Subtotal: $%.2f%n",
                    h.getNombreHuesped(),
                    h.getTipoHabitacion(),
                    h.getCantidadNoches(),
                    h.getTarifaPorNoche(),
                    subtotal);
        }
        System.out.printf("Total estimado: $%.2f%n", total);
        System.out.println("=================================================\n");
    }
}