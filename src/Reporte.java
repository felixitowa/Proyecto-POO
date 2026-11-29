import javax.swing.table.DefaultTableModel;

/**
 * Interfaz (contrato) que cumplen todos los reportes gerenciales (RF10).
 * Cada reporte sabe su titulo, sus columnas y como llenar la tabla.
 */
public interface Reporte {

    String getTitulo();

    String[] getColumnas();

    void llenarTabla(Clinica c, DefaultTableModel modelo);
}
