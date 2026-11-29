import javax.swing.table.DefaultTableModel;

/**
 * Reporte de veterinarios: numero de atenciones realizadas (finalizadas) por cada uno.
 */
public class ReporteVeterinarios implements Reporte {

    public ReporteVeterinarios() {
    }

    @Override
    public String getTitulo() {
        return "Atenciones realizadas por veterinario";
    }

    @Override
    public String[] getColumnas() {
        return new String[]{"DNI", "Veterinario", "Especialidad", "Atenciones realizadas", "Disponible"};
    }

    @Override
    public void llenarTabla(Clinica c, DefaultTableModel modelo) {
        GestionEmpleados ge = c.getGEmpleados();
        int n = ge.getNumVet();
        Veterinario[] vets = new Veterinario[n];
        for (int i = 0; i < n; i++) {
            vets[i] = ge.getVeterinario(i);
        }
        int[] cantidades = new int[n];
        for (int i = 0; i < n; i++) {
            cantidades[i] = c.getGAtenciones().contarPorVeterinario(vets[i]);
        }
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (cantidades[j] < cantidades[j + 1]) {
                    int auxC = cantidades[j];
                    cantidades[j] = cantidades[j + 1];
                    cantidades[j + 1] = auxC;
                    Veterinario auxV = vets[j];
                    vets[j] = vets[j + 1];
                    vets[j + 1] = auxV;
                }
            }
        }
        for (int i = 0; i < n; i++) {
            modelo.addRow(new Object[]{vets[i].getDni(), vets[i].getNombreCompleto(),
                vets[i].getEspecialidad(), cantidades[i], textoDisponible(vets[i])});
        }
    }

    private String textoDisponible(Veterinario v) {
        if (v.isDisponible()) {
            return "Sí";
        }
        return "No";
    }
}
