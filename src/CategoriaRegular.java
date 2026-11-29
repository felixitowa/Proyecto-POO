/**
 * Cliente con menos de 5 atenciones finalizadas: no tiene descuento especial.
 */
public class CategoriaRegular implements CategoriaCliente {

    @Override
    public double calcularDescuento(double monto) {
        return 0;
    }

    @Override
    public String getNombre() {
        return "Regular";
    }
}
