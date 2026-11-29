/**
 * Administra el arreglo de objetos AtencionVeterinaria (RF06).
 */
public class GestionAtenciones {

    private AtencionVeterinaria[] atenciones;
    private int numAte;
    private int secuencia;

    public GestionAtenciones() {
        atenciones = new AtencionVeterinaria[300];
        numAte = 0;
        secuencia = 0;
    }

    // ------------------------------------------------ getter
    public int getNumAte() {
        return numAte;
    }

    public AtencionVeterinaria getAtencion(int i) {
        return atenciones[i];
    }

    // ------------------------------------------------ lógica de negocio

    /** Crea la atención de una cita programada y la pone "En Atención". */
    public boolean iniciarAtencion(Cita c) {
        if (!c.getEstado().equals("Programada") || numAte == atenciones.length) {
            return false;
        }
        secuencia++;
        AtencionVeterinaria a = new AtencionVeterinaria(secuencia, c);
        a.iniciar();
        atenciones[numAte] = a;
        numAte++;
        return true;
    }

    /** Retorna la posición de la atención con ese código o -1 si no existe. */
    public int buscarPorCodigo(int codigo) {
        for (int i = 0; i < numAte; i++) {
            if (atenciones[i].getCodigo() == codigo) {
                return i;
            }
        }
        return -1;
    }

    /** Retorna la posición de la atención de esa cita o -1 si la cita aún no se atiende. */
    public int buscarPorCita(Cita c) {
        for (int i = 0; i < numAte; i++) {
            if (atenciones[i].getCita() == c) {
                return i;
            }
        }
        return -1;
    }

    public int contarFinalizadas() {
        int cantidad = 0;
        for (int i = 0; i < numAte; i++) {
            if (atenciones[i].getEstado().equals(AtencionVeterinaria.FINALIZADA)) {
                cantidad++;
            }
        }
        return cantidad;
    }

    /** Cantidad de atenciones finalizadas de un servicio (reporte de servicios). */
    public int contarPorServicio(Servicio s) {
        int cantidad = 0;
        for (int i = 0; i < numAte; i++) {
            if (atenciones[i].getEstado().equals(AtencionVeterinaria.FINALIZADA)
                    && atenciones[i].getCita().getServicio() == s) {
                cantidad++;
            }
        }
        return cantidad;
    }

    /** Cantidad de atenciones finalizadas de un veterinario (reporte de veterinarios). */
    public int contarPorVeterinario(Veterinario v) {
        int cantidad = 0;
        for (int i = 0; i < numAte; i++) {
            if (atenciones[i].getEstado().equals(AtencionVeterinaria.FINALIZADA)
                    && atenciones[i].getCita().getVeterinario() == v) {
                cantidad++;
            }
        }
        return cantidad;
    }
}
