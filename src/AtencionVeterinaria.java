/**
 * Atención realizada por el veterinario (RF06).
 * Estados: Programada -> En Atención -> Finalizada (o Cancelada).
 * Guarda el historial de cambios de estado y una atención finalizada ya no se modifica.
 */
public class AtencionVeterinaria {

    public static final String PROGRAMADA = "Programada";
    public static final String EN_ATENCION = "En Atención";
    public static final String FINALIZADA = "Finalizada";
    public static final String CANCELADA = "Cancelada";

    private int codigo;
    private Cita cita;
    private String diagnostico;
    private String observaciones;
    private String tratamiento;
    private DetalleMedicamento[] medicamentos;
    private int numMed;
    private String estado;
    private CambioEstado[] historial;
    private int numCambios;

    public AtencionVeterinaria(int codigo, Cita cita) {
        this.codigo = codigo;
        this.cita = cita;
        this.diagnostico = "";
        this.observaciones = "";
        this.tratamiento = "";
        this.medicamentos = new DetalleMedicamento[20];
        this.numMed = 0;
        this.historial = new CambioEstado[10];
        this.numCambios = 0;
        this.estado = "-";
        cambiarEstado(PROGRAMADA);
    }

    // ------------------------------------------------ getter
    public int getCodigo() {
        return codigo;
    }

    public Cita getCita() {
        return cita;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public String getTratamiento() {
        return tratamiento;
    }

    public String getEstado() {
        return estado;
    }

    public int getNumMed() {
        return numMed;
    }

    public DetalleMedicamento getDetalleMedicamento(int i) {
        return medicamentos[i];
    }

    public int getNumCambios() {
        return numCambios;
    }

    public CambioEstado getCambio(int i) {
        return historial[i];
    }

    public Cliente getCliente() {
        return cita.getMascota().getDueno();
    }

    // ------------------------------------------------ lógica de negocio
    public boolean iniciar() {
        if (!estado.equals(PROGRAMADA)) {
            return false;
        }
        cambiarEstado(EN_ATENCION);
        cita.cambiarEstado("En Atención");
        return true;
    }

    public boolean registrarDiagnostico(String diagnostico, String observaciones, String tratamiento) {
        if (!estado.equals(EN_ATENCION) || diagnostico.trim().isEmpty()) {
            return false;
        }
        this.diagnostico = diagnostico.trim();
        this.observaciones = observaciones.trim();
        this.tratamiento = tratamiento.trim();
        return true;
    }

    /**
     * Agrega un medicamento suministrado y lo descuenta del inventario (RF07).
     * @return "OK" o el motivo por el que no se pudo agregar.
     */
    public String agregarMedicamento(Medicamento m, int cantidad, Fecha hoy) {
        if (!estado.equals(EN_ATENCION)) {
            return "Solo se pueden agregar medicamentos a una atención en curso.";
        }
        if (cantidad <= 0) {
            return "La cantidad debe ser mayor a cero.";
        }
        if (m.estaVencido(hoy)) {
            return "No se puede usar " + m.getNombre() + ": está vencido (venció el " + m.getFechaVenc() + ").";
        }
        if (!m.hayStock(cantidad)) {
            return "Stock insuficiente de " + m.getNombre() + ". Disponible: " + m.getStock() + ".";
        }
        for (int i = 0; i < numMed; i++) {
            if (medicamentos[i].getMedicamento() == m) {
                m.descontarStock(cantidad);
                medicamentos[i].aumentarCantidad(cantidad);
                return "OK";
            }
        }
        if (numMed == medicamentos.length) {
            return "Se alcanzó el máximo de medicamentos por atención.";
        }
        m.descontarStock(cantidad);
        medicamentos[numMed] = new DetalleMedicamento(m, cantidad);
        numMed++;
        return "OK";
    }

    public boolean finalizar() {
        if (!estado.equals(EN_ATENCION) || diagnostico.isEmpty()) {
            return false;
        }
        cambiarEstado(FINALIZADA);
        cita.cambiarEstado("Atendida");
        return true;
    }

    public boolean cancelar() {
        if (!esModificable()) {
            return false;
        }
        cambiarEstado(CANCELADA);
        cita.cambiarEstado("Cancelada");
        return true;
    }

    public boolean esModificable() {
        return !estado.equals(FINALIZADA) && !estado.equals(CANCELADA);
    }

    public double calcularTotalServicio() {
        return cita.getServicio().getPrecioBase();
    }

    public double calcularTotalMedicamentos() {
        double total = 0;
        for (int i = 0; i < numMed; i++) {
            total += medicamentos[i].calcularSubtotal();
        }
        return total;
    }

    /** Cambia el estado y lo guarda en el historial (fecha y hora de la cita). */
    private void cambiarEstado(String nuevo) {
        Hora hora = cita.getHora();
        if (nuevo.equals(FINALIZADA) || nuevo.equals(CANCELADA)) {
            hora = cita.getHoraFin();
        }
        if (numCambios < historial.length) {
            historial[numCambios] = new CambioEstado(estado, nuevo, cita.getFecha(), hora);
            numCambios++;
        }
        estado = nuevo;
    }
}
