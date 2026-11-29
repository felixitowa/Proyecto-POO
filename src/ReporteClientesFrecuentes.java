import javax.swing.table.DefaultTableModel;

/**
 * Ranking de clientes con mas atenciones finalizadas.
 */
public class ReporteClientesFrecuentes implements Reporte {

    public ReporteClientesFrecuentes() {
    }

    @Override
    public String getTitulo() {
        return "Ranking de clientes (frecuente desde 5 atenciones)";
    }

    @Override
    public String[] getColumnas() {
        return new String[]{"Puesto", "DNI", "Cliente", "Atenciones finalizadas", "Categoría"};
    }

    @Override
    public void llenarTabla(Clinica c, DefaultTableModel modelo) {
        GestionClientes gc = c.getGClientes();
        int n = gc.getNumCli();
        Cliente[] clientes = new Cliente[n];
        for (int i = 0; i < n; i++) {
            clientes[i] = gc.getCliente(i);
        }
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (clientes[j].getNumAtenciones() < clientes[j + 1].getNumAtenciones()) {
                    Cliente aux = clientes[j];
                    clientes[j] = clientes[j + 1];
                    clientes[j + 1] = aux;
                }
            }
        }
        for (int i = 0; i < n; i++) {
            modelo.addRow(new Object[]{i + 1, clientes[i].getDni(), clientes[i].getNombreCompleto(),
                clientes[i].getNumAtenciones(), clientes[i].getCategoria().getNombre()});
        }
    }
}
