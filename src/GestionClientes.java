/**
 * Administra el arreglo de objetos Cliente (RF02). DNI único.
 */
public class GestionClientes {

    private Cliente[] clientes;
    private int numCli;

    public GestionClientes() {
        clientes = new Cliente[100];
        numCli = 0;
    }

    // ------------------------------------------------ getter
    public int getNumCli() {
        return numCli;
    }

    public Cliente getCliente(int i) {
        return clientes[i];
    }

    // ------------------------------------------------ lógica de negocio
    public boolean agregar(Cliente c) {
        if (numCli == clientes.length || buscarPorDni(c.getDni()) != -1) {
            return false;
        }
        clientes[numCli] = c;
        numCli++;
        return true;
    }

    /** Retorna la posición del cliente con ese DNI o -1 si no existe. */
    public int buscarPorDni(String dni) {
        for (int i = 0; i < numCli; i++) {
            if (clientes[i].getDni().equals(dni)) {
                return i;
            }
        }
        return -1;
    }

    /** Modifica el cliente existente (mismo DNI) sin reemplazar el objeto. */
    public boolean modificar(Cliente datos) {
        int p = buscarPorDni(datos.getDni());
        if (p == -1) {
            return false;
        }
        Cliente c = clientes[p];
        c.setNombres(datos.getNombres());
        c.setApellidos(datos.getApellidos());
        c.setTelefono(datos.getTelefono());
        c.setCorreo(datos.getCorreo());
        c.setDireccion(datos.getDireccion());
        return true;
    }

    public boolean eliminar(String dni) {
        int p = buscarPorDni(dni);
        if (p == -1) {
            return false;
        }
        for (int i = p; i < numCli - 1; i++) {
            clientes[i] = clientes[i + 1];
        }
        numCli--;
        return true;
    }

    public int contarFrecuentes() {
        int cantidad = 0;
        for (int i = 0; i < numCli; i++) {
            if (clientes[i].esFrecuente()) {
                cantidad++;
            }
        }
        return cantidad;
    }
}
