import javax.swing.table.DefaultTableModel;

/**
 * Consulta de boletas y facturas emitidas (RF08).
 */
public class FrmComprobantes extends javax.swing.JFrame {

    private Clinica clinica;
    private GestionComprobantes gComprobantes;
    private DefaultTableModel modelo;

    public FrmComprobantes(Clinica clinica) {
        initComponents();
        this.clinica = clinica;
        this.gComprobantes = clinica.getGComprobantes();
        modelo = (DefaultTableModel) tabla.getModel();
        cargarTabla();
    }

    private void cargarTabla() {
        modelo.setNumRows(0);
        double total = 0;
        for (int i = 0; i < gComprobantes.getNumComp(); i++) {
            Comprobante c = gComprobantes.getComprobante(i);
            Object[] fila = {c.getNumero(), c.getNumeroCompleto(), c.getTipo(), c.getFechaEmision().toString(),
                c.getNombreCliente(), Utilitario.formatoMoneda(c.getSubtotal()),
                Utilitario.formatoMoneda(c.getDescuento()), Utilitario.formatoMoneda(c.getIgv()),
                Utilitario.formatoMoneda(c.getTotal())};
            modelo.addRow(fila);
            total += c.getTotal();
        }
        lblTotal.setText("   Comprobantes: " + gComprobantes.getNumComp() + "   |   Total facturado: "
                + Utilitario.formatoMoneda(total));
        txtDetalle.setText("");
    }

    private void seleccionarFila() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            return;
        }
        int p = gComprobantes.buscarPorNumero(Integer.parseInt(modelo.getValueAt(fila, 0).toString()));
        if (p != -1) {
            txtDetalle.setText(gComprobantes.getComprobante(p).getDetalle());
            txtDetalle.setCaretPosition(0);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlFondo = new javax.swing.JPanel();
        scrollTabla = new javax.swing.JScrollPane();
        tabla = new javax.swing.JTable();
        scrollDetalle = new javax.swing.JScrollPane();
        txtDetalle = new javax.swing.JTextArea();
        pnlSur = new javax.swing.JPanel();
        btnActualizar = new javax.swing.JButton();
        lblTotal = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Comprobantes emitidos");
        getContentPane().setLayout(new java.awt.BorderLayout());

        pnlFondo.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        pnlFondo.setLayout(new java.awt.BorderLayout(8, 8));

        scrollTabla.setPreferredSize(new java.awt.Dimension(740, 400));

        tabla.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "N°", "Comprobante", "Tipo", "Fecha", "Cliente", "Subtotal", "Descuento", "IGV", "Total"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tabla.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablaMouseClicked(evt);
            }
        });
        scrollTabla.setViewportView(tabla);
        pnlFondo.add(scrollTabla, java.awt.BorderLayout.CENTER);

        scrollDetalle.setBorder(javax.swing.BorderFactory.createTitledBorder("Detalle del comprobante"));
        scrollDetalle.setPreferredSize(new java.awt.Dimension(470, 400));

        txtDetalle.setColumns(40);
        txtDetalle.setEditable(false);
        txtDetalle.setFont(new java.awt.Font("Monospaced", 0, 12)); // NOI18N
        txtDetalle.setRows(20);
        scrollDetalle.setViewportView(txtDetalle);
        pnlFondo.add(scrollDetalle, java.awt.BorderLayout.EAST);

        pnlSur.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));

        btnActualizar.setText("Actualizar");
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });
        pnlSur.add(btnActualizar);

        lblTotal.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblTotal.setText(" ");
        pnlSur.add(lblTotal);
        pnlFondo.add(pnlSur, java.awt.BorderLayout.SOUTH);
        getContentPane().add(pnlFondo, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void tablaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablaMouseClicked
        seleccionarFila();
    }//GEN-LAST:event_tablaMouseClicked

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        cargarTabla();
    }//GEN-LAST:event_btnActualizarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JPanel pnlFondo;
    private javax.swing.JPanel pnlSur;
    private javax.swing.JScrollPane scrollDetalle;
    private javax.swing.JScrollPane scrollTabla;
    private javax.swing.JTable tabla;
    private javax.swing.JTextArea txtDetalle;
    // End of variables declaration//GEN-END:variables
}
