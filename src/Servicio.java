/**
 * Servicio veterinario (consulta, vacunacion, banio, etc.).
 * descuentoPromo es un porcentaje promocional (0 a 100) que se aplica al facturar.
 */
public class Servicio {

    private String codigo;
    private String nombre;
    private double precioBase;
    private int duracionMin;
    private double descuentoPromo;

    /** Constructor sin promocion. */
    public Servicio(String codigo, String nombre, double precioBase, int duracionMin) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precioBase = precioBase;
        this.duracionMin = duracionMin;
        this.descuentoPromo = 0;
    }

    /** Constructor sobrecargado: con porcentaje de descuento promocional. */
    public Servicio(String codigo, String nombre, double precioBase, int duracionMin,
            double descuentoPromo) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precioBase = precioBase;
        this.duracionMin = duracionMin;
        this.descuentoPromo = descuentoPromo;
    }

    // ------------------------------------------------ getter - setter
    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(double precioBase) {
        this.precioBase = precioBase;
    }

    public int getDuracionMin() {
        return duracionMin;
    }

    public void setDuracionMin(int duracionMin) {
        this.duracionMin = duracionMin;
    }

    public double getDescuentoPromo() {
        return descuentoPromo;
    }

    public void setDescuentoPromo(double descuentoPromo) {
        this.descuentoPromo = descuentoPromo;
    }

    // ------------------------------------------------ logica de negocio

    /** Monto (en soles) del descuento promocional sobre el precio base. */
    public double calcularDescuentoPromo() {
        return Utilitario.redondear(precioBase * descuentoPromo / 100);
    }

    public String getDetalle() {
        return codigo + " - " + nombre + " (" + duracionMin + " min, "
                + Utilitario.formatoMoneda(precioBase) + ")";
    }
}
