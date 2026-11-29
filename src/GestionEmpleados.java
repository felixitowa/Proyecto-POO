/**
 * Administra los empleados (RF01) con arreglos de objetos.
 * - empleados: todos los empleados (administradores, recepcionistas y veterinarios).
 * - veterinarios: arreglo aparte solo con los veterinarios, para usarlos en las citas.
 * No se permiten DNI duplicados ni usuarios repetidos.
 */
public class GestionEmpleados {

    private Empleado[] empleados;
    private int numEmp;
    private Veterinario[] veterinarios;
    private int numVet;

    public GestionEmpleados() {
        empleados = new Empleado[50];
        numEmp = 0;
        veterinarios = new Veterinario[30];
        numVet = 0;
    }

    // ------------------------------------------------ getter
    public int getNumEmp() {
        return numEmp;
    }

    public Empleado getEmpleado(int i) {
        return empleados[i];
    }

    public int getNumVet() {
        return numVet;
    }

    public Veterinario getVeterinario(int i) {
        return veterinarios[i];
    }

    // ------------------------------------------------ logica de negocio

    /** Registra un administrador o recepcionista. */
    public boolean agregar(Empleado e) {
        if (numEmp == empleados.length) {
            return false;
        }
        if (buscarPorDni(e.getDni()) != -1 || buscarPorUsuario(e.getUsuario()) != -1) {
            return false;
        }
        empleados[numEmp] = e;
        numEmp++;
        return true;
    }

    /** Registra un veterinario: se guarda en los dos arreglos. */
    public boolean agregarVeterinario(Veterinario v) {
        if (numVet == veterinarios.length) {
            return false;
        }
        if (!agregar(v)) {
            return false;
        }
        veterinarios[numVet] = v;
        numVet++;
        return true;
    }

    /** Retorna la posicion del empleado con ese DNI o -1 si no existe. */
    public int buscarPorDni(String dni) {
        for (int i = 0; i < numEmp; i++) {
            if (empleados[i].getDni().equals(dni)) {
                return i;
            }
        }
        return -1;
    }

    /** Retorna la posicion del empleado con ese usuario o -1 si no existe. */
    public int buscarPorUsuario(String usuario) {
        for (int i = 0; i < numEmp; i++) {
            if (empleados[i].getUsuario().equalsIgnoreCase(usuario)) {
                return i;
            }
        }
        return -1;
    }

    /** Retorna la posicion del veterinario (en el arreglo de veterinarios) o -1. */
    public int buscarVeterinario(String dni) {
        for (int i = 0; i < numVet; i++) {
            if (veterinarios[i].getDni().equals(dni)) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Actualiza nombres, apellidos, usuario y contrasena del empleado con el DNI indicado.
     * Se modifica el objeto existente para no romper las referencias de citas y atenciones.
     */
    public boolean modificar(String dni, String nombres, String apellidos, String usuario, String contrasena) {
        int p = buscarPorDni(dni);
        if (p == -1) {
            return false;
        }
        int otro = buscarPorUsuario(usuario);
        if (otro != -1 && otro != p) {
            return false;   // el usuario ya lo usa otro empleado
        }
        Empleado e = empleados[p];
        e.setNombres(nombres);
        e.setApellidos(apellidos);
        e.setUsuario(usuario);
        e.setContrasena(contrasena);
        return true;
    }

    public boolean modificarVeterinario(String dni, String especialidad, boolean disponible) {
        int p = buscarVeterinario(dni);
        if (p == -1) {
            return false;
        }
        veterinarios[p].setEspecialidad(especialidad);
        veterinarios[p].setDisponible(disponible);
        return true;
    }

    /** Elimina al empleado (y tambien del arreglo de veterinarios si lo es). */
    public boolean eliminar(String dni) {
        int p = buscarPorDni(dni);
        if (p == -1) {
            return false;
        }
        for (int i = p; i < numEmp - 1; i++) {
            empleados[i] = empleados[i + 1];
        }
        numEmp--;
        int v = buscarVeterinario(dni);
        if (v != -1) {
            for (int i = v; i < numVet - 1; i++) {
                veterinarios[i] = veterinarios[i + 1];
            }
            numVet--;
        }
        return true;
    }

    /** Retorna la posicion del empleado si el usuario y la contrasena son correctos; si no, -1. */
    public int autenticar(String usuario, String contrasena) {
        int p = buscarPorUsuario(usuario);
        if (p != -1 && empleados[p].validarCredenciales(usuario, contrasena)) {
            return p;
        }
        return -1;
    }
}
