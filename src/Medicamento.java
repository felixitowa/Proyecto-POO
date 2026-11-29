/**
 * Medicamento del inventario (RF07).
 * mgPorKg es la dosis de referencia que usa Mascota.calcularDosis().
 */
public class Medicamento {

    private String codigo;
    private String nombre;
    private int stock;
    private double precioUnitario;
    private Fecha fechaVenc;
    private double mgPorKg;

    public Medicamento(String codigo, String nombre, int stock, double precioUnitario,
            Fecha fechaVenc, double mgPorKg) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.stock = stock;
        this.precioUnitario = precioUnitario;
        this.fechaVenc = fechaVenc;
        this.mgPorKg = mgPorKg;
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

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public Fecha getFechaVenc() {
        return fechaVenc;
    }

    public void setFechaVenc(Fecha fechaVenc) {
        this.fechaVenc = fechaVenc;
    }

    public double getMgPorKg() {
        return mgPorKg;
    }

    public void setMgPorKg(double mgPorKg) {
        this.mgPorKg = mgPorKg;
    }

    // ------------------------------------------------ lógica de negocio

    /** Está vencido si su fecha de vencimiento ya pasó respecto a "hoy". */
    public boolean estaVencido(Fecha hoy) {
        return fechaVenc.esAnteriorA(hoy);
    }

    public boolean hayStock(int cantidad) {
        return cantidad > 0 && cantidad <= stock;
    }

    public boolean descontarStock(int cantidad) {
        if (!hayStock(cantidad)) {
            return false;
        }
        stock -= cantidad;
        return true;
    }

    public String getDetalle() {
        return codigo + " - " + nombre + " (stock " + stock + ", " + Utilitario.formatoMoneda(precioUnitario)
                + ", vence " + fechaVenc + ")";
    }
}
