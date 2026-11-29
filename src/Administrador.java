public class Administrador extends Empleado {

    public Administrador(String dni, String nombres, String apellidos,
            String usuario, String contrasena) {
        super(dni, nombres, apellidos, usuario, contrasena, "Administrador");
    }

    @Override
    public String[] getPermisos() {
        return new String[]{PERM_EMPLEADOS, PERM_SERVICIOS, PERM_MEDICAMENTOS,
            PERM_REPORTES, PERM_COMPROBANTES};
    }
}
