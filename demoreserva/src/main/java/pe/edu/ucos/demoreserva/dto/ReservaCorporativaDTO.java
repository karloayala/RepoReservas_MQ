package pe.edu.ucos.demoreserva.dto;

import java.time.LocalDate;
import java.util.List;

public class ReservaCorporativaDTO {
    private String empresaSolicitante;
    private String codigoCentroCostos;
    private LocalDate fechaCheckIn;
    private List<DetalleHabitacionDTO> habitaciones;

    public ReservaCorporativaDTO() {}

    public ReservaCorporativaDTO(String empresaSolicitante, String codigoCentroCostos, LocalDate fechaCheckIn, List<DetalleHabitacionDTO> habitaciones) {
        this.empresaSolicitante = empresaSolicitante;
        this.codigoCentroCostos = codigoCentroCostos;
        this.fechaCheckIn = fechaCheckIn;
        this.habitaciones = habitaciones;
    }

    public String getEmpresaSolicitante() { return empresaSolicitante; }
    public void setEmpresaSolicitante(String empresaSolicitante) { this.empresaSolicitante = empresaSolicitante; }

    public String getCodigoCentroCostos() { return codigoCentroCostos; }
    public void setCodigoCentroCostos(String codigoCentroCostos) { this.codigoCentroCostos = codigoCentroCostos; }

    public LocalDate getFechaCheckIn() { return fechaCheckIn; }
    public void setFechaCheckIn(LocalDate fechaCheckIn) { this.fechaCheckIn = fechaCheckIn; }

    public List<DetalleHabitacionDTO> getHabitaciones() { return habitaciones; }
    public void setHabitaciones(List<DetalleHabitacionDTO> habitaciones) { this.habitaciones = habitaciones; }
}