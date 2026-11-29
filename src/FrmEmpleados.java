import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 * Gestión de personal (RF01): registrar, modificar y eliminar empleados.
 */
public class FrmEmpleados extends javax.swing.JFrame {

    private Clinica clinica;
    private GestionEmpleados gEmpleados;
    private DefaultTableModel modelo;

    public FrmEmpleados(Clinica clinica) {
        initComponents();
        this.clinica = clinica;
        this.gEmpleados = clinica.getGEmpleados();
        modelo = (DefaultTableModel) tabla.getModel();
        limpiar();
        cargarTabla();
    }

    private void cargarTabla() {
        modelo.setNumRows(0);
        for (int i = 0; i < gEmpleados.getNumEmp(); i++) {
            Empleado e = gEmpleados.getEmpleado(i);
            String especialidad = "-";
            String disponible = "-";
            int v = gEmpleados.buscarVeterinario(e.getDni());
            if (v != -1) {
                especialidad = gEmpleados.getVeterinario(v).getEspecialidad();
                if (gEmpleados.getVeterinario(v).isDisponible()) {
                    disponible = "Sí";
                } else {
                    disponible = "No";
                }
            }
            Object[] fila = {e.getDni(), e.getNombres(), e.getApellidos(), e.getUsuario(), e.getRol(),
                especialidad, disponible};
            modelo.addRow(fila);
        }
    }

    private void actualizarCamposRol() {
        boolean esVet = cboRol.getSelectedIndex() == 2;
        txtEspecialidad.setEnabled(esVet);
        chkDisponible.setEnabled(esVet);
    }

    private void seleccionarFila() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            return;
        }
        int p = gEmpleados.buscarPorDni(modelo.getValueAt(fila, 0).toString());
        if (p == -1) {
            return;
        }
        Empleado e = gEmpleados.getEmpleado(p);
        txtDni.setText(e.getDni());
        txtNombres.setText(e.getNombres());
        txtApellidos.setText(e.getApellidos());
        txtUsuario.setText(e.getUsuario());
        txtContrasena.setText(e.getContrasena());
        cboRol.setSelectedItem(e.getRol());
        int v = gEmpleados.buscarVeterinario(e.getDni());
        if (v != -1) {
            txtEspecialidad.setText(gEmpleados.getVeterinario(v).getEspecialidad());
            chkDisponible.setSelected(gEmpleados.getVeterinario(v).isDisponible());
        } else {
            txtEspecialidad.setText("");
            chkDisponible.setSelected(true);
        }
        txtDni.setEditable(false);   // el DNI identifica al empleado
        cboRol.setEnabled(false);    // el rol no se cambia
        btnRegistrar.setEnabled(false);
    }

    /** Retorna el mensaje de error, o un texto vacío si los datos son correctos. */
    private String validarFormulario() {
        if (!Utilitario.esDni(txtDni.getText())) {
            return "El DNI debe tener exactamente 8 dígitos.";
        }
        if (Utilitario.estaVacio(txtNombres.getText()) || Utilitario.estaVacio(txtApellidos.getText())) {
            return "Los nombres y apellidos son obligatorios.";
        }
        if (Utilitario.estaVacio(txtUsuario.getText()) || txtUsuario.getText().trim().contains(" ")) {
            return "El usuario es obligatorio y no debe tener espacios.";
        }
        if (txtContrasena.getText().trim().length() < 4) {
            return "La contraseña debe tener al menos 4 caracteres.";
        }
        if (cboRol.getSelectedIndex() == 2 && Utilitario.estaVacio(txtEspecialidad.getText())) {
            return "Ingrese la especialidad del veterinario.";
        }
        return "";
    }

    private void registrar() {
        String error = validarFormulario();
        if (!error.isEmpty()) {
            JOptionPane.showMessageDialog(this, error, "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String dni = txtDni.getText().trim();
        String nom = txtNombres.getText().trim();
        String ape = txtApellidos.getText().trim();
        String usu = txtUsuario.getText().trim();
        String con = txtContrasena.getText().trim();
        if (gEmpleados.buscarPorDni(dni) != -1) {
            JOptionPane.showMessageDialog(this, "Ya existe un empleado con ese DNI.", "DNI duplicado",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (gEmpleados.buscarPorUsuario(usu) != -1) {
            JOptionPane.showMessageDialog(this, "El usuario ya está en uso. Elija otro.", "Usuario repetido",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }
        boolean ok;
        if (cboRol.getSelectedIndex() == 0) {
            ok = gEmpleados.agregar(new Administrador(dni, nom, ape, usu, con));
        } else if (cboRol.getSelectedIndex() == 1) {
            ok = gEmpleados.agregar(new Recepcionista(dni, nom, ape, usu, con));
        } else {
            Veterinario v = new Veterinario(dni, nom, ape, usu, con, txtEspecialidad.getText().trim());
            v.setDisponible(chkDisponible.isSelected());
            ok = gEmpleados.agregarVeterinario(v);
        }
        if (ok) {
            JOptionPane.showMessageDialog(this, "Empleado registrado correctamente.");
            cargarTabla();
            limpiar();
        } else {
            JOptionPane.showMessageDialog(this, "No hay espacio para más empleados.", "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void modificar() {
        if (txtDni.isEditable()) {
            JOptionPane.showMessageDialog(this, "Seleccione un empleado de la tabla.");
            return;
        }
        String error = validarFormulario();
        if (!error.isEmpty()) {
            JOptionPane.showMessageDialog(this, error, "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String dni = txtDni.getText().trim();
        boolean ok = gEmpleados.modificar(dni, txtNombres.getText().trim(), txtApellidos.getText().trim(),
                txtUsuario.getText().trim(), txtContrasena.getText().trim());
        if (!ok) {
            JOptionPane.showMessageDialog(this, "El usuario ya está en uso por otro empleado.",
                    "Usuario repetido", JOptionPane.ERROR_MESSAGE);
            return;
        }
        gEmpleados.modificarVeterinario(dni, txtEspecialidad.getText().trim(), chkDisponible.isSelected());
        JOptionPane.showMessageDialog(this, "Datos del empleado actualizados.");
        cargarTabla();
        limpiar();
    }

    private void eliminar() {
        if (txtDni.isEditable()) {
            JOptionPane.showMessageDialog(this, "Seleccione un empleado de la tabla.");
            return;
        }
        String dni = txtDni.getText().trim();
        Empleado e = gEmpleados.getEmpleado(gEmpleados.buscarPorDni(dni));
        if (e == clinica.getUsuarioActual()) {
            JOptionPane.showMessageDialog(this, "No puede eliminar al usuario con el que inició sesión.",
                    "No permitido", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int v = gEmpleados.buscarVeterinario(dni);
        if (v != -1 && clinica.getGCitas().tieneCitasVeterinario(gEmpleados.getVeterinario(v))) {
            JOptionPane.showMessageDialog(this, "No se puede eliminar: el veterinario tiene citas registradas.\n"
                    + "Puede marcarlo como NO disponible.", "No permitido", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int r = JOptionPane.showConfirmDialog(this, "¿Eliminar a " + e.getNombreCompleto() + "?",
                "Confirmar", JOptionPane.YES_NO_OPTION);
        if (r == JOptionPane.YES_OPTION && gEmpleados.eliminar(dni)) {
            JOptionPane.showMessageDialog(this, "Empleado eliminado.");
            cargarTabla();
            limpiar();
        }
    }

    private void limpiar() {
        txtDni.setText("");
        txtNombres.setText("");
        txtApellidos.setText("");
        txtUsuario.setText("");
        txtContrasena.setText("");
        txtEspecialidad.setText("");
        chkDisponible.setSelected(true);
        txtDni.setEditable(true);
        cboRol.setEnabled(true);
        cboRol.setSelectedIndex(0);
        btnRegistrar.setEnabled(true);
        tabla.clearSelection();
        actualizarCamposRol();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlFondo = new javax.swing.JPanel();
        pnlDatos = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtDni = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        cboRol = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        txtNombres = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtUsuario = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtApellidos = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txtContrasena = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        txtEspecialidad = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        chkDisponible = new javax.swing.JCheckBox();
        scrollTabla = new javax.swing.JScrollPane();
        tabla = new javax.swing.JTable();
        pnlBotones = new javax.swing.JPanel();
        btnRegistrar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Gestión de personal");
        getContentPane().setLayout(new java.awt.BorderLayout());

        pnlFondo.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        pnlFondo.setLayout(new java.awt.BorderLayout(8, 8));

        pnlDatos.setBorder(javax.swing.BorderFactory.createTitledBorder("Datos del empleado"));
        pnlDatos.setLayout(new java.awt.GridLayout(4, 4, 8, 6));

        jLabel1.setText("DNI (8 dígitos):");
        pnlDatos.add(jLabel1);

        pnlDatos.add(txtDni);

        jLabel2.setText("Rol:");
        pnlDatos.add(jLabel2);

        cboRol.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Administrador", "Recepcionista", "Veterinario" }));
        cboRol.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboRolActionPerformed(evt);
            }
        });
        pnlDatos.add(cboRol);

        jLabel3.setText("Nombres:");
        pnlDatos.add(jLabel3);

        pnlDatos.add(txtNombres);

        jLabel4.setText("Usuario:");
        pnlDatos.add(jLabel4);

        pnlDatos.add(txtUsuario);

        jLabel5.setText("Apellidos:");
        pnlDatos.add(jLabel5);

        pnlDatos.add(txtApellidos);

        jLabel6.setText("Contraseña (mín. 4):");
        pnlDatos.add(jLabel6);

        pnlDatos.add(txtContrasena);

        jLabel7.setText("Especialidad (veterinario):");
        pnlDatos.add(jLabel7);

        pnlDatos.add(txtEspecialidad);

        jLabel8.setText("");
        pnlDatos.add(jLabel8);

        chkDisponible.setSelected(true);
        chkDisponible.setText("Disponible para citas");
        pnlDatos.add(chkDisponible);
        pnlFondo.add(pnlDatos, java.awt.BorderLayout.NORTH);

        scrollTabla.setPreferredSize(new java.awt.Dimension(860, 260));

        tabla.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "DNI", "Nombres", "Apellidos", "Usuario", "Rol", "Especialidad", "Disponible"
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

    private void cboRolActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboRolActionPerformed
        actualizarCamposRol();
    }//GEN-LAST:event_cboRolActionPerformed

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
    private javax.swing.JComboBox<String> cboRol;
    private javax.swing.JCheckBox chkDisponible;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel pnlBotones;
    private javax.swing.JPanel pnlDatos;
    private javax.swing.JPanel pnlFondo;
    private javax.swing.JScrollPane scrollTabla;
    private javax.swing.JTable tabla;
    private javax.swing.JTextField txtApellidos;
    private javax.swing.JTextField txtContrasena;
    private javax.swing.JTextField txtDni;
    private javax.swing.JTextField txtEspecialidad;
    private javax.swing.JTextField txtNombres;
    private javax.swing.JTextField txtUsuario;
    // End of variables declaration//GEN-END:variables
}
