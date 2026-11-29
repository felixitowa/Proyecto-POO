import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 * Gestión de clientes (RF02): registrar, modificar y eliminar.
 */
public class FrmClientes extends javax.swing.JFrame {

    private Clinica clinica;
    private GestionClientes gClientes;
    private DefaultTableModel modelo;

    public FrmClientes(Clinica clinica) {
        initComponents();
        this.clinica = clinica;
        this.gClientes = clinica.getGClientes();
        modelo = (DefaultTableModel) tabla.getModel();
        limpiar();
        cargarTabla();
    }

    private void cargarTabla() {
        modelo.setNumRows(0);
        for (int i = 0; i < gClientes.getNumCli(); i++) {
            Cliente c = gClientes.getCliente(i);
            Object[] fila = {c.getDni(), c.getNombres(), c.getApellidos(), c.getTelefono(), c.getCorreo(),
                c.getDireccion(), c.getNumAtenciones(), c.getCategoria().getNombre()};
            modelo.addRow(fila);
        }
    }

    private void mostrarCliente(Cliente c) {
        txtDni.setText(c.getDni());
        txtNombres.setText(c.getNombres());
        txtApellidos.setText(c.getApellidos());
        txtTelefono.setText(c.getTelefono());
        txtCorreo.setText(c.getCorreo());
        txtDireccion.setText(c.getDireccion());
        txtDni.setEditable(false);
        btnRegistrar.setEnabled(false);
    }

    private void seleccionarFila() {
        int fila = tabla.getSelectedRow();
        if (fila != -1) {
            int p = gClientes.buscarPorDni(modelo.getValueAt(fila, 0).toString());
            if (p != -1) {
                mostrarCliente(gClientes.getCliente(p));
            }
        }
    }

    private void buscar() {
        int p = gClientes.buscarPorDni(txtBuscar.getText().trim());
        if (p == -1) {
            JOptionPane.showMessageDialog(this, "No existe un cliente con ese DNI.");
            return;
        }
        mostrarCliente(gClientes.getCliente(p));
    }

    /** Retorna el mensaje de error, o un texto vacío si los datos son correctos. */
    private String validarFormulario() {
        if (!Utilitario.esDni(txtDni.getText())) {
            return "El DNI debe tener exactamente 8 dígitos.";
        }
        if (Utilitario.estaVacio(txtNombres.getText()) || Utilitario.estaVacio(txtApellidos.getText())) {
            return "Los nombres y apellidos son obligatorios.";
        }
        if (!Utilitario.esTelefono(txtTelefono.getText())) {
            return "El teléfono debe tener 9 dígitos y empezar con 9.";
        }
        if (!Utilitario.esCorreo(txtCorreo.getText())) {
            return "El correo electrónico no es válido (ejemplo: nombre@correo.com).";
        }
        if (Utilitario.estaVacio(txtDireccion.getText())) {
            return "La dirección es obligatoria.";
        }
        return "";
    }

    private Cliente crearDesdeFormulario() {
        return new Cliente(txtDni.getText().trim(), txtNombres.getText().trim(), txtApellidos.getText().trim(),
                txtTelefono.getText().trim(), txtCorreo.getText().trim(), txtDireccion.getText().trim());
    }

    private void registrar() {
        String error = validarFormulario();
        if (!error.isEmpty()) {
            JOptionPane.showMessageDialog(this, error, "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (gClientes.buscarPorDni(txtDni.getText().trim()) != -1) {
            JOptionPane.showMessageDialog(this, "Ya existe un cliente con ese DNI.", "DNI duplicado",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (gClientes.agregar(crearDesdeFormulario())) {
            JOptionPane.showMessageDialog(this, "Cliente registrado correctamente.");
            cargarTabla();
            limpiar();
        } else {
            JOptionPane.showMessageDialog(this, "No hay espacio para más clientes.");
        }
    }

    private void modificar() {
        if (txtDni.isEditable()) {
            JOptionPane.showMessageDialog(this, "Seleccione un cliente de la tabla.");
            return;
        }
        String error = validarFormulario();
        if (!error.isEmpty()) {
            JOptionPane.showMessageDialog(this, error, "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (gClientes.modificar(crearDesdeFormulario())) {
            JOptionPane.showMessageDialog(this, "Datos del cliente actualizados.");
            cargarTabla();
            limpiar();
        }
    }

    private void eliminar() {
        if (txtDni.isEditable()) {
            JOptionPane.showMessageDialog(this, "Seleccione un cliente de la tabla.");
            return;
        }
        String dni = txtDni.getText().trim();
        if (clinica.getGMascotas().contarPorCliente(dni) > 0) {
            JOptionPane.showMessageDialog(this, "No se puede eliminar: el cliente tiene mascotas registradas.",
                    "No permitido", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Cliente c = gClientes.getCliente(gClientes.buscarPorDni(dni));
        int r = JOptionPane.showConfirmDialog(this, "¿Eliminar al cliente " + c.getNombreCompleto() + "?",
                "Confirmar", JOptionPane.YES_NO_OPTION);
        if (r == JOptionPane.YES_OPTION && gClientes.eliminar(dni)) {
            JOptionPane.showMessageDialog(this, "Cliente eliminado.");
            cargarTabla();
            limpiar();
        }
    }

    private void limpiar() {
        txtDni.setText("");
        txtNombres.setText("");
        txtApellidos.setText("");
        txtTelefono.setText("");
        txtCorreo.setText("");
        txtDireccion.setText("");
        txtDni.setEditable(true);
        btnRegistrar.setEnabled(true);
        tabla.clearSelection();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlFondo = new javax.swing.JPanel();
        pnlDatos = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtDni = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        txtTelefono = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtNombres = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtCorreo = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtApellidos = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txtDireccion = new javax.swing.JTextField();
        scrollTabla = new javax.swing.JScrollPane();
        tabla = new javax.swing.JTable();
        pnlBotones = new javax.swing.JPanel();
        btnRegistrar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        txtBuscar = new javax.swing.JTextField();
        btnBuscar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Gestión de clientes");
        getContentPane().setLayout(new java.awt.BorderLayout());

        pnlFondo.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        pnlFondo.setLayout(new java.awt.BorderLayout(8, 8));

        pnlDatos.setBorder(javax.swing.BorderFactory.createTitledBorder("Datos del cliente (todos obligatorios)"));
        pnlDatos.setLayout(new java.awt.GridLayout(3, 4, 8, 6));

        jLabel1.setText("DNI (8 dígitos):");
        pnlDatos.add(jLabel1);

        pnlDatos.add(txtDni);

        jLabel2.setText("Teléfono (9 dígitos):");
        pnlDatos.add(jLabel2);

        pnlDatos.add(txtTelefono);

        jLabel3.setText("Nombres:");
        pnlDatos.add(jLabel3);

        pnlDatos.add(txtNombres);

        jLabel4.setText("Correo electrónico:");
        pnlDatos.add(jLabel4);

        pnlDatos.add(txtCorreo);

        jLabel5.setText("Apellidos:");
        pnlDatos.add(jLabel5);

        pnlDatos.add(txtApellidos);

        jLabel6.setText("Dirección:");
        pnlDatos.add(jLabel6);

        pnlDatos.add(txtDireccion);
        pnlFondo.add(pnlDatos, java.awt.BorderLayout.NORTH);

        scrollTabla.setPreferredSize(new java.awt.Dimension(980, 260));

        tabla.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "DNI", "Nombres", "Apellidos", "Teléfono", "Correo", "Dirección", "Atenciones", "Categoría"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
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

        jLabel7.setText("     DNI:");
        pnlBotones.add(jLabel7);

        txtBuscar.setColumns(10);
        pnlBotones.add(txtBuscar);

        btnBuscar.setText("Buscar por DNI");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });
        pnlBotones.add(btnBuscar);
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

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        buscar();
    }//GEN-LAST:event_btnBuscarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscar;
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
    private javax.swing.JTextField txtApellidos;
    private javax.swing.JTextField txtBuscar;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JTextField txtDireccion;
    private javax.swing.JTextField txtDni;
    private javax.swing.JTextField txtNombres;
    private javax.swing.JTextField txtTelefono;
    // End of variables declaration//GEN-END:variables
}
