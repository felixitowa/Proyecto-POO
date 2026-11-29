/**
 * Administra el arreglo de objetos Servicio (RF04).
 */
public class GestionServicios {

    private Servicio[] servicios;
    private int numServ;

    public GestionServicios() {
        servicios = new Servicio[30];
        numServ = 0;
    }

    // ------------------------------------------------ getter
    public int getNumServ() {
        return numServ;
    }

    public Servicio getServicio(int i) {
        return servicios[i];
    }

    // ------------------------------------------------ lógica de negocio
    public boolean agregar(Servicio s) {
        if (numServ == servicios.length || buscarPorCodigo(s.getCodigo()) != -1) {
            return false;
        }
        servicios[numServ] = s;
        numServ++;
        return true;
    }

    /** Retorna la posición del servicio con ese código o -1 si no existe. */
    public int buscarPorCodigo(String codigo) {
        for (int i = 0; i < numServ; i++) {
            if (servicios[i].getCodigo().equalsIgnoreCase(codigo)) {
                return i;
            }
        }
        return -1;
    }

    public boolean modificar(Servicio datos) {
        int p = buscarPorCodigo(datos.getCodigo());
        if (p == -1) {
            return false;
        }
        Servicio s = servicios[p];
        s.setNombre(datos.getNombre());
        s.setPrecioBase(datos.getPrecioBase());
        s.setDuracionMin(datos.getDuracionMin());
        s.setDescuentoPromo(datos.getDescuentoPromo());
        return true;
    }

    public boolean eliminar(String codigo) {
        int p = buscarPorCodigo(codigo);
        if (p == -1) {
            return false;
        }
        for (int i = p; i < numServ - 1; i++) {
            servicios[i] = servicios[i + 1];
        }
        numServ--;
        return true;
    }
}
