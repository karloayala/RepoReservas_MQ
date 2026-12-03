package pe.edu.ucos.demoreserva.dto;

public class DetalleHabitacionDTO {
    private String tipoHabitacion;
    private int cantidadNoches;
    private String nombreHuesped;
    private double tarifaPorNoche;

    public DetalleHabitacionDTO() {}

    public DetalleHabitacionDTO(String tipoHabitacion, int cantidadNoches, String nombreHuesped, double tarifaPorNoche) {
        this.tipoHabitacion = tipoHabitacion;
        this.cantidadNoches = cantidadNoches;
        this.nombreHuesped = nombreHuesped;
        this.tarifaPorNoche = tarifaPorNoche;
    }

    public String getTipoHabitacion() { return tipoHabitacion; }
    public void setTipoHabitacion(String tipoHabitacion) { this.tipoHabitacion = tipoHabitacion; }

    public int getCantidadNoches() { return cantidadNoches; }
    public void setCantidadNoches(int cantidadNoches) { this.cantidadNoches = cantidadNoches; }

    public String getNombreHuesped() { return nombreHuesped; }
    public void setNombreHuesped(String nombreHuesped) { this.nombreHuesped = nombreHuesped; }

    public double getTarifaPorNoche() { return tarifaPorNoche; }
    public void setTarifaPorNoche(double tarifaPorNoche) { this.tarifaPorNoche = tarifaPorNoche; }
}