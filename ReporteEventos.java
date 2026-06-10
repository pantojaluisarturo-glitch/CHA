public class ReporteEventos {
    private String tipoEvento;
    private String fecha;
    private String hora;
    private String detalle;

    // Constructor
    public ReporteEventos(String tipoEvento, String fecha, String hora, String detalle) {
        this.tipoEvento = tipoEvento;
        this.fecha = fecha;
        this.hora = hora;
        this.detalle = detalle;
    }

    // Métodos para obtener la información
    public String getTipoEvento() { return tipoEvento; }
    public String getFecha() { return fecha; }
    public String getHora() { return hora; }
    public String getDetalle() { return detalle; }
}