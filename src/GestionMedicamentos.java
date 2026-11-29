/**
 * Administra el arreglo de objetos Medicamento (inventario, RF07).
 */
public class GestionMedicamentos {

    private Medicamento[] medicamentos;
    private int numMed;

    public GestionMedicamentos() {
        medicamentos = new Medicamento[100];
        numMed = 0;
    }

    // ------------------------------------------------ getter
    public int getNumMed() {
        return numMed;
    }

    public Medicamento getMedicamento(int i) {
        return medicamentos[i];
    }

    // ------------------------------------------------ lógica de negocio
    public boolean agregar(Medicamento m) {
        if (numMed == medicamentos.length || buscarPorCodigo(m.getCodigo()) != -1) {
            return false;
        }
        medicamentos[numMed] = m;
        numMed++;
        return true;
    }

    /** Retorna la posición del medicamento con ese código o -1 si no existe. */
    public int buscarPorCodigo(String codigo) {
        for (int i = 0; i < numMed; i++) {
            if (medicamentos[i].getCodigo().equalsIgnoreCase(codigo)) {
                return i;
            }
        }
        return -1;
    }

    public boolean modificar(Medicamento datos) {
        int p = buscarPorCodigo(datos.getCodigo());
        if (p == -1) {
            return false;
        }
        Medicamento m = medicamentos[p];
        m.setNombre(datos.getNombre());
        m.setStock(datos.getStock());
        m.setPrecioUnitario(datos.getPrecioUnitario());
        m.setFechaVenc(datos.getFechaVenc());
        m.setMgPorKg(datos.getMgPorKg());
        return true;
    }

    public boolean eliminar(String codigo) {
        int p = buscarPorCodigo(codigo);
        if (p == -1) {
            return false;
        }
        for (int i = p; i < numMed - 1; i++) {
            medicamentos[i] = medicamentos[i + 1];
        }
        numMed--;
        return true;
    }
}
