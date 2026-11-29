import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 * Reportes gerenciales (RF10). Todos los reportes se manejan con una
 * variable de tipo Reporte (interfaz): polimorfismo.
 */
public class FrmReportes extends javax.swing.JFrame {

    private Clinica clinica;

    public FrmReportes(Clinica clinica) {
        initComponents();
        this.clinica = clinica;
        Fecha hoy = clinica.getFechaHoy();
        txtDesde.setText(new Fecha(1, hoy.getMes(), hoy.getAnio()).toString());
        txtHasta.setText(hoy.toString());
        actualizarFiltros();
        generar();
    }

    private void actualizarFiltros() {
        boolean esIngresos = cboReporte.getSelectedIndex() == 1;
        txtDesde.setEnabled(esIngresos);
        txtHasta.setEnabled(esIngresos);
    }

    private void generar() {
        Reporte reporte;   // variable del tipo de la interfaz
        if (cboReporte.getSelectedIndex() == 0) {
            reporte = new ReporteServicios();
        } else if (cboReporte.getSelectedIndex() == 1) {
            Fecha desde = new Fecha(txtDesde.getText());
            Fecha hasta = new Fecha(txtHasta.getText());
            if (!desde.esValida() || !hasta.esValida()) {
                JOptionPane.showMessageDialog(this, "Ingrese fechas válidas (dd/mm/aaaa).",
                        "Fechas inválidas", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (hasta.esAnteriorA(desde)) {
                JOptionPane.showMessageDialog(this, "La fecha 'Hasta' no puede ser anterior a 'Desde'.",
                        "Rango inválido", JOptionPane.WARNING_MESSAGE);
                return;
            }
            reporte = new ReporteIngresos(desde, hasta);
        } else if (cboReporte.getSelectedIndex() == 2) {
            reporte = new ReporteVeterinarios();
        } else {
            reporte = new ReporteClientesFrecuentes();
        }
        DefaultTableModel modelo = new DefaultTableModel(reporte.getColumnas(), 0);
        reporte.llenarTabla(clinica, modelo);   // cada reporte llena la tabla a su manera
        tabla.setModel(modelo);
        lblTitulo.setText(reporte.getTitulo());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlFondo = new javax.swing.JPanel();
        pnlFiltros = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        cboReporte = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        txtDesde = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtHasta = new javax.swing.JTextField();
        btnGenerar = new javax.swing.JButton();
        pnlCentro = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        scrollTabla = new javax.swing.JScrollPane();
        tabla = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Reportes gerenciales");
        getContentPane().setLayout(new java.awt.BorderLayout());

        pnlFondo.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        pnlFondo.setLayout(new java.awt.BorderLayout(8, 8));

        pnlFiltros.setBorder(javax.swing.BorderFactory.createTitledBorder("Opciones"));
        pnlFiltros.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));

        jLabel1.setText("Reporte:");
        pnlFiltros.add(jLabel1);

        cboReporte.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Servicios más solicitados", "Ingresos por fechas", "Atenciones por veterinario", "Ranking de clientes frecuentes" }));
        cboReporte.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboReporteActionPerformed(evt);
            }
        });
        pnlFiltros.add(cboReporte);

        jLabel2.setText("   Desde:");
        pnlFiltros.add(jLabel2);

        txtDesde.setColumns(9);
        pnlFiltros.add(txtDesde);

        jLabel3.setText("Hasta:");
        pnlFiltros.add(jLabel3);

        txtHasta.setColumns(9);
        pnlFiltros.add(txtHasta);

        btnGenerar.setText("Generar reporte");
        btnGenerar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGenerarActionPerformed(evt);
            }
        });
        pnlFiltros.add(btnGenerar);
        pnlFondo.add(pnlFiltros, java.awt.BorderLayout.NORTH);

        pnlCentro.setLayout(new java.awt.BorderLayout(5, 5));

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitulo.setText(" ");
        pnlCentro.add(lblTitulo, java.awt.BorderLayout.NORTH);

        scrollTabla.setPreferredSize(new java.awt.Dimension(820, 320));

        tabla.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Resultado"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollTabla.setViewportView(tabla);
        pnlCentro.add(scrollTabla, java.awt.BorderLayout.CENTER);
        pnlFondo.add(pnlCentro, java.awt.BorderLayout.CENTER);
        getContentPane().add(pnlFondo, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cboReporteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboReporteActionPerformed
        actualizarFiltros();
    }//GEN-LAST:event_cboReporteActionPerformed

    private void btnGenerarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGenerarActionPerformed
        generar();
    }//GEN-LAST:event_btnGenerarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnGenerar;
    private javax.swing.JComboBox<String> cboReporte;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel pnlCentro;
    private javax.swing.JPanel pnlFiltros;
    private javax.swing.JPanel pnlFondo;
    private javax.swing.JScrollPane scrollTabla;
    private javax.swing.JTable tabla;
    private javax.swing.JTextField txtDesde;
    private javax.swing.JTextField txtHasta;
    // End of variables declaration//GEN-END:variables
}
