/**
 * Cliente con 5 o más atenciones finalizadas: 10% de descuento en servicios.
 */
public class CategoriaFrecuente implements CategoriaCliente {

    public static final double PORCENTAJE = 0.10;

    @Override
    public double calcularDescuento(double monto) {
        return Math.round(monto * PORCENTAJE * 100) / 100.0;
    }

    @Override
    public String getNombre() {
        return "Cliente Frecuente";
    }
}
