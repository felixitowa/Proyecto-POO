public class Veterinario extends Empleado {

    private String especialidad;
    private boolean disponible;

    public Veterinario(String dni, String nombres, String apellidos,
            String usuario, String contrasena, String especialidad) {
        super(dni, nombres, apellidos, usuario, contrasena, "Veterinario");
        this.especialidad = especialidad;
        this.disponible = true;
    }

    // ------------------------------------------------ getter - setter
    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    // ------------------------------------------------ logica de negocio
    @Override
    public String[] getPermisos() {
        return new String[]{PERM_ATENCIONES};
    }

    @Override
    public String getDetalle() {
        return super.getDetalle() + " - " + especialidad + (disponible ? "" : " [NO DISPONIBLE]");
    }
}
