/**
 * Medicamento suministrado en una atención, con su cantidad.
 */
public class DetalleMedicamento {

    private Medicamento medicamento;
    private int cantidad;

    public DetalleMedicamento(Medicamento medicamento, int cantidad) {
        this.medicamento = medicamento;
        this.cantidad = cantidad;
    }

    public Medicamento getMedicamento() {
        return medicamento;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void aumentarCantidad(int cantidad) {
        this.cantidad += cantidad;
    }

    public double calcularSubtotal() {
        return medicamento.getPrecioUnitario() * cantidad;
    }
}
