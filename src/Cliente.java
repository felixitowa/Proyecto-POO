/**
 * Cliente (dueño de mascotas). Hereda de Persona (RF02).
 * Su categoría cambia a "Cliente Frecuente" al llegar a 5 atenciones finalizadas (RF09).
 */
public class Cliente extends Persona {

    public static final int ATENCIONES_PARA_FRECUENTE = 5;

    private String telefono;
    private String correo;
    private String direccion;
    private int numAtenciones;
    private CategoriaCliente categoria;

    public Cliente(String dni, String nombres, String apellidos,
            String telefono, String correo, String direccion) {
        super(dni, nombres, apellidos);
        this.telefono = telefono;
        this.correo = correo;
        this.direccion = direccion;
        this.numAtenciones = 0;
        this.categoria = new CategoriaRegular();
    }

    // ------------------------------------------------ getter - setter
    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public int getNumAtenciones() {
        return numAtenciones;
    }

    public CategoriaCliente getCategoria() {
        return categoria;
    }

    // ------------------------------------------------ lógica de negocio
    public void registrarAtencionFinalizada() {
        numAtenciones++;
        actualizarCategoria();
    }

    public boolean esFrecuente() {
        return numAtenciones >= ATENCIONES_PARA_FRECUENTE;
    }

    /** Al llegar a 5 atenciones finalizadas el cliente pasa a la categoría frecuente. */
    public void actualizarCategoria() {
        if (esFrecuente()) {
            categoria = new CategoriaFrecuente();
        }
    }

    /** El descuento lo calcula la categoría (polimorfismo con interfaz). */
    public double calcularDescuento(double monto) {
        return categoria.calcularDescuento(monto);
    }

    @Override
    public String getDetalle() {
        return getNombreCompleto() + " (DNI " + dni + ") - " + categoria.getNombre();
    }
}
