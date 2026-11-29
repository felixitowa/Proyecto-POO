/**
 * Administra el arreglo de comprobantes (Boleta y Factura juntas, RF08).
 */
public class GestionComprobantes {

    private Comprobante[] comprobantes;
    private int numComp;

    public GestionComprobantes() {
        comprobantes = new Comprobante[300];
        numComp = 0;
    }

    // ------------------------------------------------ getter
    public int getNumComp() {
        return numComp;
    }

    public int getCapacidad() {
        return comprobantes.length;
    }

    public Comprobante getComprobante(int i) {
        return comprobantes[i];
    }

    // ------------------------------------------------ lógica de negocio
    public boolean generarBoleta(AtencionVeterinaria a, Fecha hoy) {
        if (numComp == comprobantes.length) {
            return false;
        }
        comprobantes[numComp] = new Boleta(a, hoy);
        numComp++;
        return true;
    }

    public boolean generarFactura(AtencionVeterinaria a, Fecha hoy, String ruc, String razonSocial) {
        if (numComp == comprobantes.length || !Factura.esRucValido(ruc) || Utilitario.estaVacio(razonSocial)) {
            return false;
        }
        comprobantes[numComp] = new Factura(a, hoy, ruc.trim(), razonSocial.trim());
        numComp++;
        return true;
    }

    /** Retorna la posición del comprobante con ese número o -1 si no existe. */
    public int buscarPorNumero(int numero) {
        for (int i = 0; i < numComp; i++) {
            if (comprobantes[i].getNumero() == numero) {
                return i;
            }
        }
        return -1;
    }

    /** Retorna la posición del comprobante de esa atención o -1 si no existe. */
    public int buscarPorAtencion(AtencionVeterinaria a) {
        for (int i = 0; i < numComp; i++) {
            if (comprobantes[i].getAtencion() == a) {
                return i;
            }
        }
        return -1;
    }

    private boolean estaEnRango(Comprobante c, Fecha inicio, Fecha fin) {
        return !c.getFechaEmision().esAnteriorA(inicio) && !fin.esAnteriorA(c.getFechaEmision());
    }

    public double totalIngresos(Fecha inicio, Fecha fin) {
        double total = 0;
        for (int i = 0; i < numComp; i++) {
            if (estaEnRango(comprobantes[i], inicio, fin)) {
                total += comprobantes[i].getTotal();
            }
        }
        return Utilitario.redondear(total);
    }

    public Comprobante[] listarEntreFechas(Fecha inicio, Fecha fin) {
        int cantidad = 0;
        for (int i = 0; i < numComp; i++) {
            if (estaEnRango(comprobantes[i], inicio, fin)) {
                cantidad++;
            }
        }
        Comprobante[] lista = new Comprobante[cantidad];
        int k = 0;
        for (int i = 0; i < numComp; i++) {
            if (estaEnRango(comprobantes[i], inicio, fin)) {
                lista[k] = comprobantes[i];
                k++;
            }
        }
        return lista;
    }
}
