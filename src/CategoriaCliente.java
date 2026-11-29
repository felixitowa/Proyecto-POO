/**
 * Interfaz para la categoría del cliente (RF09).
 * Cada categoría calcula su descuento a su manera (polimorfismo).
 */
public interface CategoriaCliente {

    double calcularDescuento(double monto);

    String getNombre();
}
