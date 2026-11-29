/**
 * Línea (concepto) de un comprobante: servicio o medicamento.
 */
public class DetalleComprobante {

    private String concepto;
    private int cantidad;
    private double precioUnit;

    public DetalleComprobante(String concepto, int cantidad, double precioUnit) {
        this.concepto = concepto;
        this.cantidad = cantidad;
        this.precioUnit = precioUnit;
    }

    public String getConcepto() {
        return concepto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getPrecioUnit() {
        return precioUnit;
    }

    public double calcularImporte() {
        return cantidad * precioUnit;
    }
}
