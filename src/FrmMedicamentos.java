import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 * Gestión de medicamentos e inventario (RF07).
 */
public class FrmMedicamentos extends javax.swing.JFrame {

    private Clinica clinica;
    private GestionMedicamentos gMedicamentos;
    private DefaultTableModel modelo;

    public FrmMedicamentos(Clinica clinica) {
        initComponents();
        this.clinica = clinica;
        this.gMedicamentos = clinica.getGMedicamentos();
        modelo = (DefaultTableModel) tabla.getModel();
        limpiar();
        cargarTabla();
    }

    private void cargarTabla() {
        modelo.setNumRows(0);
        Fecha hoy = clinica.getFechaHoy();
        for (int i = 0; i < gMedicamentos.getNumMed(); i++) {
            Medicamento m = gMedicamentos.getMedicamento(i);
            String estado = "Vigente";
            if (m.estaVencido(hoy)) {
                estado = "VENCIDO";
            } else if (m.getStock() == 0) {
                estado = "Sin stock";
            }
            Object[] fila = {m.getCodigo(), m.getNombre(), m.getStock(), Utilitario.formatoMoneda(m.getPrecioUnitario()),
                m.getFechaVenc().toString(), m.getMgPorKg(), estado};
            modelo.addRow(fila);
        }
    }

    private void seleccionarFila() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            return;
        }
        int p = gMedicamentos.buscarPorCodigo(modelo.getValueAt(fila, 0).toString());
        if (p == -1) {
            return;
        }
        Medicamento m = gMedicamentos.getMedicamento(p);
        txtCodigo.setText(m.getCodigo());
        txtNombre.setText(m.getNombre());
        txtStock.setText(String.valueOf(m.getStock()));
        txtPrecio.setText(String.valueOf(m.getPrecioUnitario()));
        txtVencimiento.setText(m.getFechaVenc().toString());
        txtMgPorKg.setText(String.valueOf(m.getMgPorKg()));
        txtCodigo.setEditable(false);
        btnRegistrar.setEnabled(false);
    }

    /** Retorna el mensaje de error, o un texto vacío si los datos son correctos. */
    private String validarFormulario() {
        if (Utilitario.estaVacio(txtCodigo.getText()) || Utilitario.estaVacio(txtNombre.getText())) {
            return "El código y el nombre son obligatorios.";
        }
        if (!Utilitario.esEntero(txtStock.getText()) || Integer.parseInt(txtStock.getText().trim()) < 0) {
            return "El stock debe ser un número entero mayor o igual a cero.";
        }
        if (!Utilitario.esDecimal(txtPrecio.getText()) || Double.parseDouble(txtPrecio.getText().trim()) <= 0) {
            return "El precio unitario debe ser un número mayor a cero.";
        }
        if (!new Fecha(txtVencimiento.getText()).esValida()) {
            return "La fecha de vencimiento no es válida (dd/mm/aaaa).";
        }
        if (!Utilitario.esDecimal(txtMgPorKg.getText()) || Double.parseDouble(txtMgPorKg.getText().trim()) < 0) {
            return "La dosis de referencia (mg/kg) debe ser un número mayor o igual a cero.";
        }
        return "";
    }

    private Medicamento crearDesdeFormulario() {
        return new Medicamento(txtCodigo.getText().trim().toUpperCase(), txtNombre.getText().trim(),
                Integer.parseInt(txtStock.getText().trim()), Double.parseDouble(txtPrecio.getText().trim()),
                new Fecha(txtVencimiento.getText()), Double.parseDouble(txtMgPorKg.getText().trim()));
    }

    private void registrar() {
        String error = validarFormulario();
        if (!error.isEmpty()) {
            JOptionPane.showMessageDialog(this, error, "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Medicamento m = crearDesdeFormulario();
        if (gMedicamentos.buscarPorCodigo(m.getCodigo()) != -1) {
            JOptionPane.showMessageDialog(this, "Ya existe un medicamento con ese código.", "Código duplicado",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (m.estaVencido(clinica.getFechaHoy())) {
            JOptionPane.showMessageDialog(this, "No se puede registrar un medicamento que ya está vencido.",
                    "Medicamento vencido", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (gMedicamentos.agregar(m)) {
            JOptionPane.showMessageDialog(this, "Medicamento registrado.");
            cargarTabla();
            limpiar();
        }
    }

    private void modificar() {
        if (txtCodigo.isEditable()) {
            JOptionPane.showMessageDialog(this, "Seleccione un medicamento de la tabla.");
            return;
        }
        String error = validarFormulario();
        if (!error.isEmpty()) {
            JOptionPane.showMessageDialog(this, error, "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (gMedicamentos.modificar(crearDesdeFormulario())) {
            JOptionPane.showMessageDialog(this, "Medicamento actualizado.");
            cargarTabla();
            limpiar();
        }
    }

    private void eliminar() {
        if (txtCodigo.isEditable()) {
            JOptionPane.showMessageDialog(this, "Seleccione un medicamento de la tabla.");
            return;
        }
        int r = JOptionPane.showConfirmDialog(this, "¿Eliminar el medicamento " + txtNombre.getText() + "?",
                "Confirmar", JOptionPane.YES_NO_OPTION);
        if (r == JOptionPane.YES_OPTION && gMedicamentos.eliminar(txtCodigo.getText())) {
            JOptionPane.showMessageDialog(this, "Medicamento eliminado del inventario.");
            cargarTabla();
            limpiar();
        }
    }

    private void limpiar() {
        txtCodigo.setText("");
        txtNombre.setText("");
        txtStock.setText("");
        txtPrecio.setText("");
        txtVencimiento.setText("");
        txtMgPorKg.setText("0");
        txtCodigo.setEditable(true);
        btnRegistrar.setEnabled(true);
        tabla.clearSelection();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlFondo = new javax.swing.JPanel();
        pnlDatos = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtCodigo = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        txtStock = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtPrecio = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtVencimiento = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txtMgPorKg = new javax.swing.JTextField();
        scrollTabla = new javax.swing.JScrollPane();
        tabla = new javax.swing.JTable();
        pnlBotones = new javax.swing.JPanel();
        btnRegistrar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Medicamentos e inventario");
        getContentPane().setLayout(new java.awt.BorderLayout());

        pnlFondo.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        pnlFondo.setLayout(new java.awt.BorderLayout(8, 8));

        pnlDatos.setBorder(javax.swing.BorderFactory.createTitledBorder("Datos del medicamento"));
        pnlDatos.setLayout(new java.awt.GridLayout(3, 4, 8, 6));

        jLabel1.setText("Código (ej. MED05):");
        pnlDatos.add(jLabel1);

        pnlDatos.add(txtCodigo);

        jLabel2.setText("Stock (unidades):");
        pnlDatos.add(jLabel2);

        pnlDatos.add(txtStock);

        jLabel3.setText("Nombre:");
        pnlDatos.add(jLabel3);

        pnlDatos.add(txtNombre);

        jLabel4.setText("Precio unitario (S/):");
        pnlDatos.add(jLabel4);

        pnlDatos.add(txtPrecio);

        jLabel5.setText("Vencimiento (dd/mm/aaaa):");
        pnlDatos.add(jLabel5);

        pnlDatos.add(txtVencimiento);

        jLabel6.setText("Dosis de referencia (mg/kg):");
        pnlDatos.add(jLabel6);

        pnlDatos.add(txtMgPorKg);
        pnlFondo.add(pnlDatos, java.awt.BorderLayout.NORTH);

        scrollTabla.setPreferredSize(new java.awt.Dimension(880, 240));

        tabla.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código", "Nombre", "Stock", "Precio unitario", "Vencimiento", "Dosis (mg/kg)", "Estado"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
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

        pnlBotones.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER));

        btnRegistrar.setText("Registrar");
        btnRegistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarActionPerformed(evt);
            }
        });
        pnlBotones.add(btnRegistrar);

        btnModificar.setText("Modificar");
        btnModificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarActionPerformed(evt);
            }
        });
        pnlBotones.add(btnModificar);

        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });
        pnlBotones.add(btnEliminar);

        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });
        pnlBotones.add(btnLimpiar);
        pnlFondo.add(pnlBotones, java.awt.BorderLayout.SOUTH);
        getContentPane().add(pnlFondo, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void tablaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablaMouseClicked
        seleccionarFila();
    }//GEN-LAST:event_tablaMouseClicked

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarActionPerformed
        registrar();
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarActionPerformed
        modificar();
    }//GEN-LAST:event_btnModificarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        eliminar();
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiar();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnModificar;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel pnlBotones;
    private javax.swing.JPanel pnlDatos;
    private javax.swing.JPanel pnlFondo;
    private javax.swing.JScrollPane scrollTabla;
    private javax.swing.JTable tabla;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextField txtMgPorKg;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtPrecio;
    private javax.swing.JTextField txtStock;
    private javax.swing.JTextField txtVencimiento;
    // End of variables declaration//GEN-END:variables
}
