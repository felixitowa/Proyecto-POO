public class Recepcionista extends Empleado {

    public Recepcionista(String dni, String nombres, String apellidos,
            String usuario, String contrasena) {
        super(dni, nombres, apellidos, usuario, contrasena, "Recepcionista");
    }

    @Override
    public String[] getPermisos() {
        return new String[]{PERM_CLIENTES, PERM_MASCOTAS, PERM_CITAS, PERM_COMPROBANTES};
    }
}
