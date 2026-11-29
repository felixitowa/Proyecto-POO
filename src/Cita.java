/**
 * Cita programada por el recepcionista (RF05).
 * Estados: Programada, En Atención, Atendida, Cancelada.
 */
public class Cita {

    private static int contador = 0;   // número correlativo compartido

    private int numero;
    private Mascota mascota;
    private Veterinario veterinario;
    private Servicio servicio;
    private Fecha fecha;
    private Hora hora;
    private String estado;

    public Cita(Mascota mascota, Veterinario veterinario, Servicio servicio, Fecha fecha, Hora hora) {
        this.mascota = mascota;
        this.veterinario = veterinario;
        this.servicio = servicio;
        this.fecha = fecha;
        this.hora = hora;
        this.estado = "Programada";
        this.numero = 0;   // se asigna al registrarse (solo si pasa las validaciones)
    }

    // ------------------------------------------------ getter
    public int getNumero() {
        return numero;
    }

    public Mascota getMascota() {
        return mascota;
    }

    public Veterinario getVeterinario() {
        return veterinario;
    }

    public Servicio getServicio() {
        return servicio;
    }

    public Fecha getFecha() {
        return fecha;
    }

    public Hora getHora() {
        return hora;
    }

    public String getEstado() {
        return estado;
    }

    // ------------------------------------------------ lógica de negocio
    public void asignarNumero() {
        contador++;
        numero = contador;
    }

    public Hora getHoraFin() {
        return hora.sumarMinutos(servicio.getDuracionMin());
    }

    /** true si ambas citas son el mismo día y sus horarios se superponen. */
    public boolean seCruzaCon(Cita otra) {
        if (!fecha.esIgualA(otra.fecha)) {
            return false;
        }
        return hora.esAnteriorA(otra.getHoraFin()) && otra.hora.esAnteriorA(getHoraFin());
    }

    public void cambiarEstado(String nuevo) {
        estado = nuevo;
    }

    public String getDetalle() {
        return "Cita N° " + numero + ": " + mascota.getNombre() + " - " + servicio.getNombre()
                + " - " + fecha + " " + hora + " a " + getHoraFin() + " con " + veterinario.getNombreCompleto();
    }
}
