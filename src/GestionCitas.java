/**
 * Administra el arreglo de objetos Cita (RF05) y valida cada cita antes de registrarla.
 */
public class GestionCitas {

    public static final int HORA_APERTURA = 8;    // 08:00
    public static final int HORA_CIERRE = 20;     // 20:00

    private Cita[] citas;
    private int numCitas;

    public GestionCitas() {
        citas = new Cita[300];
        numCitas = 0;
    }

    // ------------------------------------------------ getter
    public int getNumCitas() {
        return numCitas;
    }

    public Cita getCita(int i) {
        return citas[i];
    }

    // ------------------------------------------------ lógica de negocio

    /**
     * Registra la cita si cumple todas las validaciones.
     * @return "OK" si se registró, o el motivo del rechazo.
     */
    public String registrar(Cita c, Fecha hoy) {
        String resultado = validarCita(c, hoy);
        if (!resultado.equals("OK")) {
            return resultado;
        }
        if (numCitas == citas.length) {
            return "No hay espacio para registrar más citas.";
        }
        c.asignarNumero();
        citas[numCitas] = c;
        numCitas++;
        return "OK";
    }

    public String validarCita(Cita c, Fecha hoy) {
        if (!c.getMascota().getEstado().equals("Activo")) {
            return "La mascota " + c.getMascota().getNombre() + " no está activa.";
        }
        if (!c.getVeterinario().isDisponible()) {
            return "El veterinario " + c.getVeterinario().getNombreCompleto() + " no está disponible.";
        }
        if (!c.getFecha().esValida()) {
            return "La fecha de la cita no es válida.";
        }
        if (c.getFecha().esAnteriorA(hoy)) {
            return "No se puede programar una cita en una fecha pasada (hoy es " + hoy + ").";
        }
        if (!c.getHora().esValida()) {
            return "La hora de la cita no es válida.";
        }
        if (!estaEnHorarioAtencion(c)) {
            return "Fuera del horario de atención (" + String.format("%02d", HORA_APERTURA) + ":00 a "
                    + HORA_CIERRE + ":00). La cita iría de " + c.getHora() + " a " + c.getHoraFin() + ".";
        }
        int p = buscarCruce(c);
        if (p != -1) {
            Cita cruce = citas[p];
            if (cruce.getVeterinario() == c.getVeterinario()) {
                return "Cruce de horario: el veterinario ya tiene la cita N° " + cruce.getNumero()
                        + " de " + cruce.getHora() + " a " + cruce.getHoraFin() + ".";
            }
            return "Cruce de horario: la mascota ya tiene la cita N° " + cruce.getNumero()
                    + " de " + cruce.getHora() + " a " + cruce.getHoraFin() + ".";
        }
        return "OK";
    }

    public boolean estaEnHorarioAtencion(Cita c) {
        return c.getHora().aMinutos() >= HORA_APERTURA * 60
                && c.getHoraFin().aMinutos() <= HORA_CIERRE * 60;
    }

    public boolean hayCruceHorario(Cita c) {
        return buscarCruce(c) != -1;
    }

    /**
     * Busca una cita no cancelada del mismo veterinario o de la misma mascota que se superponga.
     * @return la posición de esa cita o -1 si no hay cruce.
     */
    private int buscarCruce(Cita c) {
        for (int i = 0; i < numCitas; i++) {
            Cita otra = citas[i];
            boolean mismoVet = otra.getVeterinario() == c.getVeterinario();
            boolean mismaMascota = otra.getMascota() == c.getMascota();
            if (!otra.getEstado().equals("Cancelada") && (mismoVet || mismaMascota) && otra.seCruzaCon(c)) {
                return i;
            }
        }
        return -1;
    }

    /** Retorna la posición de la cita con ese número o -1 si no existe. */
    public int buscarPorNumero(int numero) {
        for (int i = 0; i < numCitas; i++) {
            if (citas[i].getNumero() == numero) {
                return i;
            }
        }
        return -1;
    }

    /** Citas pendientes (Programada o En Atención) de un veterinario. */
    public Cita[] listarPendientesPorVeterinario(Veterinario v) {
        int cantidad = 0;
        for (int i = 0; i < numCitas; i++) {
            if (esPendienteDe(citas[i], v)) {
                cantidad++;
            }
        }
        Cita[] lista = new Cita[cantidad];
        int k = 0;
        for (int i = 0; i < numCitas; i++) {
            if (esPendienteDe(citas[i], v)) {
                lista[k] = citas[i];
                k++;
            }
        }
        return lista;
    }

    private boolean esPendienteDe(Cita c, Veterinario v) {
        boolean pendiente = c.getEstado().equals("Programada") || c.getEstado().equals("En Atención");
        return pendiente && c.getVeterinario() == v;
    }

    /** Solo se pueden cancelar citas que todavía están programadas. */
    public boolean cancelar(int numero) {
        int p = buscarPorNumero(numero);
        if (p == -1 || !citas[p].getEstado().equals("Programada")) {
            return false;
        }
        citas[p].cambiarEstado("Cancelada");
        return true;
    }

    public boolean tieneCitasMascota(Mascota m) {
        for (int i = 0; i < numCitas; i++) {
            if (citas[i].getMascota() == m) {
                return true;
            }
        }
        return false;
    }

    public boolean tieneCitasVeterinario(Veterinario v) {
        for (int i = 0; i < numCitas; i++) {
            if (citas[i].getVeterinario() == v) {
                return true;
            }
        }
        return false;
    }

    public boolean tieneCitasServicio(Servicio s) {
        for (int i = 0; i < numCitas; i++) {
            if (citas[i].getServicio() == s) {
                return true;
            }
        }
        return false;
    }
}
