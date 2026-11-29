/**
 * Empleado de la clinica. Es abstracta: cada rol define sus propios permisos.
 */
public abstract class Empleado extends Persona {

    // Permisos (opciones del menu) que puede tener un rol
    public static final String PERM_EMPLEADOS = "EMPLEADOS";
    public static final String PERM_SERVICIOS = "SERVICIOS";
    public static final String PERM_MEDICAMENTOS = "MEDICAMENTOS";
    public static final String PERM_REPORTES = "REPORTES";
    public static final String PERM_CLIENTES = "CLIENTES";
    public static final String PERM_MASCOTAS = "MASCOTAS";
    public static final String PERM_CITAS = "CITAS";
    public static final String PERM_COMPROBANTES = "COMPROBANTES";
    public static final String PERM_ATENCIONES = "ATENCIONES";

    protected String usuario;
    protected String contrasena;
    protected String rol;

    public Empleado(String dni, String nombres, String apellidos,
            String usuario, String contrasena, String rol) {
        super(dni, nombres, apellidos);
        this.usuario = usuario;
        this.contrasena = contrasena;
        this.rol = rol;
    }

    // ------------------------------------------------ getter - setter
    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public String getRol() {
        return rol;
    }

    // ------------------------------------------------ logica de negocio
    public boolean validarCredenciales(String usu, String con) {
        return usuario.equalsIgnoreCase(usu) && contrasena.equals(con);
    }

    /** Opciones del menu que puede ver este empleado (cada rol las sobrescribe). */
    public abstract String[] getPermisos();

    public boolean tienePermiso(String permiso) {
        String[] permisos = getPermisos();
        for (int i = 0; i < permisos.length; i++) {
            if (permisos[i].equals(permiso)) {
                return true;
            }
        }
        return false;
    }


    @Override
    public String getDetalle() {
        return rol + ": " + getNombreCompleto() + " (DNI " + dni + ", usuario " + usuario + ")";
    }
}
