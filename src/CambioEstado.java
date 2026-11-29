/**
 * Registro de un cambio de estado de una atención (historial, RF06).
 */
public class CambioEstado {

    private String estadoAnterior;
    private String estadoNuevo;
    private Fecha fecha;
    private Hora hora;

    public CambioEstado(String estadoAnterior, String estadoNuevo, Fecha fecha, Hora hora) {
        this.estadoAnterior = estadoAnterior;
        this.estadoNuevo = estadoNuevo;
        this.fecha = fecha;
        this.hora = hora;
    }

    public String getEstadoAnterior() {
        return estadoAnterior;
    }

    public String getEstadoNuevo() {
        return estadoNuevo;
    }

    public Fecha getFecha() {
        return fecha;
    }

    public Hora getHora() {
        return hora;
    }

    public String getDetalle() {
        return fecha + " " + hora + "   " + estadoAnterior + "  ->  " + estadoNuevo;
    }
}
