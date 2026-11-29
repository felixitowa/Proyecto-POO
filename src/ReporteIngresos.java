import javax.swing.table.DefaultTableModel;

/**
 * Reporte de ingresos: total ingresado por cada fecha dentro de un rango.
 */
public class ReporteIngresos implements Reporte {

    private Fecha fechaInicio;
    private Fecha fechaFin;

    public ReporteIngresos(Fecha fechaInicio, Fecha fechaFin) {
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
    }

    @Override
    public String getTitulo() {
        return "Ingresos del " + fechaInicio + " al " + fechaFin;
    }

    @Override
    public String[] getColumnas() {
        return new String[]{"Fecha", "N. comprobantes", "Subtotal - descuentos", "IGV", "Total ingresado"};
    }

    @Override
    public void llenarTabla(Clinica c, DefaultTableModel modelo) {
        Comprobante[] lista = c.getGComprobantes().listarEntreFechas(fechaInicio, fechaFin);
        int n = lista.length;
        // ordenamiento burbuja por fecha de emision
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (lista[j].getFechaEmision().compararCon(lista[j + 1].getFechaEmision()) > 0) {
                    Comprobante aux = lista[j];
                    lista[j] = lista[j + 1];
                    lista[j + 1] = aux;
                }
            }
        }
        double granTotal = 0;
        int i = 0;
        while (i < n) {
            // se agrupan los comprobantes que tienen la misma fecha
            Fecha f = lista[i].getFechaEmision();
            int cantidad = 0;
            double base = 0;
            double igv = 0;
            double total = 0;
            while (i < n && lista[i].getFechaEmision().esIgualA(f)) {
                cantidad++;
                base += lista[i].getTotal() - lista[i].getIgv();
                igv += lista[i].getIgv();
                total += lista[i].getTotal();
                i++;
            }
            granTotal += total;
            modelo.addRow(new Object[]{f.toString(), cantidad, Utilitario.formatoMoneda(base),
                Utilitario.formatoMoneda(igv), Utilitario.formatoMoneda(total)});
        }
        modelo.addRow(new Object[]{"TOTAL", n, "", "", Utilitario.formatoMoneda(granTotal)});
    }
}
