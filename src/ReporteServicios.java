import javax.swing.table.DefaultTableModel;

/**
 * Reporte de servicios mas solicitados: cantidad de atenciones finalizadas por servicio.
 */
public class ReporteServicios implements Reporte {

    public ReporteServicios() {
    }

    @Override
    public String getTitulo() {
        return "Servicios más solicitados";
    }

    @Override
    public String[] getColumnas() {
        return new String[]{"Puesto", "Código", "Servicio", "Atenciones finalizadas"};
    }

    @Override
    public void llenarTabla(Clinica c, DefaultTableModel modelo) {
        GestionServicios gs = c.getGServicios();
        GestionAtenciones ga = c.getGAtenciones();
        int n = gs.getNumServ();
        Servicio[] servicios = new Servicio[n];
        int[] cantidades = new int[n];
        for (int i = 0; i < n; i++) {
            servicios[i] = gs.getServicio(i);
            cantidades[i] = ga.contarPorServicio(servicios[i]);
        }
        // ordenamiento burbuja de mayor a menor
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (cantidades[j] < cantidades[j + 1]) {
                    int auxC = cantidades[j];
                    cantidades[j] = cantidades[j + 1];
                    cantidades[j + 1] = auxC;
                    Servicio auxS = servicios[j];
                    servicios[j] = servicios[j + 1];
                    servicios[j + 1] = auxS;
                }
            }
        }
        for (int i = 0; i < n; i++) {
            modelo.addRow(new Object[]{i + 1, servicios[i].getCodigo(), servicios[i].getNombre(), cantidades[i]});
        }
    }
}
