import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 * Gestión de servicios veterinarios (RF04).
 */
public class FrmServicios extends javax.swing.JFrame {

    private Clinica clinica;
    private GestionServicios gServicios;
    private DefaultTableModel modelo;

    public FrmServicios(Clinica clinica) {
        initComponents();
        this.clinica = clinica;
        this.gServicios = clinica.getGServicios();
        modelo = (DefaultTableModel) tabla.getModel();
        limpiar();
        cargarTabla();
    }

    private void cargarTabla() {
        modelo.setNumRows(0);
        for (int i = 0; i < gServicios.getNumServ(); i++) {
            Servicio s = gServicios.getServicio(i);
            Object[] fila = {s.getCodigo(), s.getNombre(), Utilitario.formatoMoneda(s.getPrecioBase()),
                s.getDuracionMin(), s.getDescuentoPromo()};
            modelo.addRow(fila);
        }
    }

    private void seleccionarFila() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            return;
        }
        int p = gServicios.buscarPorCodigo(modelo.getValueAt(fila, 0).toString());
        if (p == -1) {
            return;
        }
        Servicio s = gServicios.getServicio(p);
        txtCodigo.setText(s.getCodigo());
        txtNombre.setText(s.getNombre());
        txtPrecio.setText(String.valueOf(s.getPrecioBase()));
        txtDuracion.setText(String.valueOf(s.getDuracionMin()));
        txtPromo.setText(String.valueOf(s.getDescuentoPromo()));
        txtCodigo.setEditable(false);
        btnRegistrar.setEnabled(false);
    }

    /** Retorna el mensaje de error, o un texto vacío si los datos son correctos. */
    private String validarFormulario() {
        if (Utilitario.estaVacio(txtCodigo.getText()) || Utilitario.estaVacio(txtNombre.getText())) {
            return "El código y el nombre son obligatorios.";
        }
        if (!Utilitario.esDecimal(txtPrecio.getText()) || Double.parseDouble(txtPrecio.getText().trim()) <= 0) {
            return "El precio base debe ser un número mayor a cero.";
        }
        if (!Utilitario.esEntero(txtDuracion.getText()) || Integer.parseInt(txtDuracion.getText().trim()) <= 0) {
            return "La duración debe ser un número entero de minutos mayor a cero.";
        }
        if (!Utilitario.esDecimal(txtPromo.getText()) || Double.parseDouble(txtPromo.getText().trim()) < 0
                || Double.parseDouble(txtPromo.getText().trim()) > 100) {
            return "El descuento promocional debe estar entre 0 y 100.";
        }
        return "";
    }

    private Servicio crearDesdeFormulario() {
        return new Servicio(txtCodigo.getText().trim().toUpperCase(), txtNombre.getText().trim(),
                Double.parseDouble(txtPrecio.getText().trim()), Integer.parseInt(txtDuracion.getText().trim()),
                Double.parseDouble(txtPromo.getText().trim()));
    }

    private void registrar() {
        String error = validarFormulario();
        if (!error.isEmpty()) {
            JOptionPane.showMessageDialog(this, error, "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Servicio s = crearDesdeFormulario();
        if (gServicios.buscarPorCodigo(s.getCodigo()) != -1) {
            JOptionPane.showMessageDialog(this, "Ya existe un servicio con ese código.", "Código duplicado",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (gServicios.agregar(s)) {
            JOptionPane.showMessageDialog(this, "Servicio registrado correctamente.");
            cargarTabla();
            limpiar();
        } else {
            JOptionPane.showMessageDialog(this, "No hay espacio para más servicios.");
        }
    }

    private void modificar() {
        if (txtCodigo.isEditable()) {
            JOptionPane.showMessageDialog(this, "Seleccione un servicio de la tabla.");
            return;
        }
        String error = validarFormulario();
        if (!error.isEmpty()) {
            JOptionPane.showMessageDialog(this, error, "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (gServicios.modificar(crearDesdeFormulario())) {
            JOptionPane.showMessageDialog(this, "Servicio actualizado.");
            cargarTabla();
            limpiar();
        }
    }

    private void eliminar() {
        if (txtCodigo.isEditable()) {
            JOptionPane.showMessageDialog(this, "Seleccione un servicio de la tabla.");
            return;
        }
        Servicio s = gServicios.getServicio(gServicios.buscarPorCodigo(txtCodigo.getText().trim()));
        if (clinica.getGCitas().tieneCitasServicio(s)) {
            JOptionPane.showMessageDialog(this, "No se puede eliminar: hay citas registradas con este servicio.",
                    "No permitido", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int r = JOptionPane.showConfirmDialog(this, "¿Eliminar el servicio " + s.getNombre() + "?",
                "Confirmar", JOptionPane.YES_NO_OPTION);
        if (r == JOptionPane.YES_OPTION && gServicios.eliminar(s.getCodigo())) {
            JOptionPane.showMessageDialog(this, "Servicio eliminado.");
            cargarTabla();
            limpiar();
        }
    }

    private void limpiar() {
        txtCodigo.setText("");
        txtNombre.setText("");
        txtPrecio.setText("");
        txtDuracion.setText("");
        txtPromo.setText("0");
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
        txtPrecio = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtDuracion = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtPromo = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        scrollTabla = new javax.swing.JScrollPane();
        tabla = new javax.swing.JTable();
        pnlBotones = new javax.swing.JPanel();
        btnRegistrar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Gestión de servicios veterinarios");
        getContentPane().setLayout(new java.awt.BorderLayout());

        pnlFondo.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        pnlFondo.setLayout(new java.awt.BorderLayout(8, 8));

        pnlDatos.setBorder(javax.swing.BorderFactory.createTitledBorder("Datos del servicio"));
        pnlDatos.setLayout(new java.awt.GridLayout(3, 4, 8, 6));

        jLabel1.setText("Código (ej. S007):");
        pnlDatos.add(jLabel1);

        pnlDatos.add(txtCodigo);

        jLabel2.setText("Precio base (S/):");
        pnlDatos.add(jLabel2);

        pnlDatos.add(txtPrecio);

        jLabel3.setText("Nombre:");
        pnlDatos.add(jLabel3);

        pnlDatos.add(txtNombre);

        jLabel4.setText("Duración estimada (min):");
        pnlDatos.add(jLabel4);

        pnlDatos.add(txtDuracion);

        jLabel5.setText("Descuento promocional (%):");
        pnlDatos.add(jLabel5);

        pnlDatos.add(txtPromo);

        jLabel6.setText("");
        pnlDatos.add(jLabel6);

        jLabel7.setText("");
        pnlDatos.add(jLabel7);
        pnlFondo.add(pnlDatos, java.awt.BorderLayout.NORTH);

        scrollTabla.setPreferredSize(new java.awt.Dimension(760, 240));

        tabla.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código", "Nombre", "Precio base", "Duración (min)", "Promoción (%)"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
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
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel pnlBotones;
    private javax.swing.JPanel pnlDatos;
    private javax.swing.JPanel pnlFondo;
    private javax.swing.JScrollPane scrollTabla;
    private javax.swing.JTable tabla;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextField txtDuracion;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtPrecio;
    private javax.swing.JTextField txtPromo;
    // End of variables declaration//GEN-END:variables
}
