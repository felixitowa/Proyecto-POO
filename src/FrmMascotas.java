import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 * Gestión de mascotas (RF03). Permite calcular la dosis sugerida,
 * que cada tipo de mascota calcula a su manera (polimorfismo).
 */
public class FrmMascotas extends javax.swing.JFrame {

    private Clinica clinica;
    private GestionMascotas gMascotas;
    private DefaultTableModel modelo;

    public FrmMascotas(Clinica clinica) {
        initComponents();
        this.clinica = clinica;
        this.gMascotas = clinica.getGMascotas();
        modelo = (DefaultTableModel) tabla.getModel();
        cargarDuenos();
        limpiar();
        cargarTabla();
    }

    private void cargarDuenos() {
        cboDueno.removeAllItems();
        GestionClientes gc = clinica.getGClientes();
        for (int i = 0; i < gc.getNumCli(); i++) {
            Cliente c = gc.getCliente(i);
            cboDueno.addItem(c.getDni() + " - " + c.getNombreCompleto());
        }
    }

    private void cargarTabla() {
        modelo.setNumRows(0);
        Fecha hoy = clinica.getFechaHoy();
        for (int i = 0; i < gMascotas.getNumMas(); i++) {
            Mascota m = gMascotas.getMascota(i);
            Object[] fila = {m.getCodigo(), m.getNombre(), m.getEspecie(), m.getRaza(), m.getSexo(),
                m.getFechaNac().toString(), m.calcularEdad(hoy) + " años", m.getPeso(),
                m.getNombreCaracteristica() + ": " + m.getCaracteristica(), m.getEstado(),
                m.getDueno().getNombreCompleto()};
            modelo.addRow(fila);
        }
    }

    /** Muestra el campo del dato propio según el tipo elegido. */
    private void actualizarCamposTipo() {
        int tipo = cboTipo.getSelectedIndex();
        cboTamano.setEnabled(tipo == 0);
        chkOpcion.setEnabled(tipo != 0);
        if (tipo == 0) {
            lblCaracteristica.setText("Tamaño:");
        } else if (tipo == 1) {
            lblCaracteristica.setText("Esterilizado:");
            chkOpcion.setText("Esterilizado");
        } else {
            lblCaracteristica.setText("Puede volar:");
            chkOpcion.setText("Puede volar");
        }
    }

    private void seleccionarFila() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            return;
        }
        int p = gMascotas.buscarPorCodigo(modelo.getValueAt(fila, 0).toString());
        if (p == -1) {
            return;
        }
        Mascota m = gMascotas.getMascota(p);
        cboDueno.setSelectedItem(m.getDueno().getDni() + " - " + m.getDueno().getNombreCompleto());
        txtCodigo.setText(m.getCodigo());
        txtNombre.setText(m.getNombre());
        cboTipo.setSelectedItem(m.getEspecie());
        txtRaza.setText(m.getRaza());
        cboSexo.setSelectedItem(m.getSexo());
        txtFechaNac.setText(m.getFechaNac().toString());
        txtPeso.setText(String.valueOf(m.getPeso()));
        cboEstado.setSelectedItem(m.getEstado());
        if (m.getEspecie().equals("Perro")) {
            cboTamano.setSelectedItem(m.getCaracteristica());
        } else {
            chkOpcion.setSelected(m.getCaracteristica().equals("Sí"));
        }
        cboTipo.setEnabled(false);   // el tipo de mascota no se puede cambiar
        btnRegistrar.setEnabled(false);
    }

    /** Retorna el mensaje de error, o un texto vacío si los datos son correctos. */
    private String validarFormulario() {
        Fecha fechaNac = new Fecha(txtFechaNac.getText());
        if (cboDueno.getSelectedIndex() == -1) {
            return "Primero registre al cliente (dueño) de la mascota.";
        }
        if (Utilitario.estaVacio(txtNombre.getText()) || Utilitario.estaVacio(txtRaza.getText())) {
            return "El nombre y la raza son obligatorios.";
        }
        if (!fechaNac.esValida()) {
            return "La fecha de nacimiento no es válida (dd/mm/aaaa).";
        }
        if (clinica.getFechaHoy().esAnteriorA(fechaNac)) {
            return "La fecha de nacimiento no puede ser futura.";
        }
        if (!Utilitario.esDecimal(txtPeso.getText()) || Double.parseDouble(txtPeso.getText().trim()) <= 0) {
            return "El peso debe ser un número mayor a cero.";
        }
        return "";
    }

    /** Crea un Perro, Gato o Ave con los datos del formulario. */
    private Mascota crearDesdeFormulario(String codigo) {
        String dni = cboDueno.getSelectedItem().toString().split(" - ")[0];
        Cliente dueno = clinica.getGClientes().getCliente(clinica.getGClientes().buscarPorDni(dni));
        String nombre = txtNombre.getText().trim();
        String raza = txtRaza.getText().trim();
        String sexo = cboSexo.getSelectedItem().toString();
        Fecha fechaNac = new Fecha(txtFechaNac.getText());
        double peso = Double.parseDouble(txtPeso.getText().trim());
        Mascota m;
        if (cboTipo.getSelectedIndex() == 0) {
            m = new Perro(codigo, nombre, raza, sexo, fechaNac, peso, dueno, cboTamano.getSelectedItem().toString());
        } else if (cboTipo.getSelectedIndex() == 1) {
            m = new Gato(codigo, nombre, raza, sexo, fechaNac, peso, dueno, chkOpcion.isSelected());
        } else {
            m = new Ave(codigo, nombre, raza, sexo, fechaNac, peso, dueno, chkOpcion.isSelected());
        }
        m.setEstado(cboEstado.getSelectedItem().toString());
        return m;
    }

    private void registrar() {
        String error = validarFormulario();
        if (!error.isEmpty()) {
            JOptionPane.showMessageDialog(this, error, "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Mascota m = crearDesdeFormulario(gMascotas.generarCodigo());
        if (gMascotas.agregar(m)) {
            JOptionPane.showMessageDialog(this, "Mascota registrada con el código " + m.getCodigo() + ".");
            cargarTabla();
            limpiar();
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo registrar la mascota.");
        }
    }

    private void modificar() {
        if (btnRegistrar.isEnabled()) {
            JOptionPane.showMessageDialog(this, "Seleccione una mascota de la tabla.");
            return;
        }
        String error = validarFormulario();
        if (!error.isEmpty()) {
            JOptionPane.showMessageDialog(this, error, "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (gMascotas.modificar(crearDesdeFormulario(txtCodigo.getText()))) {
            JOptionPane.showMessageDialog(this, "Datos de la mascota actualizados.");
            cargarTabla();
            limpiar();
        }
    }

    private void eliminar() {
        if (btnRegistrar.isEnabled()) {
            JOptionPane.showMessageDialog(this, "Seleccione una mascota de la tabla.");
            return;
        }
        Mascota m = gMascotas.getMascota(gMascotas.buscarPorCodigo(txtCodigo.getText()));
        if (clinica.getGCitas().tieneCitasMascota(m)) {
            JOptionPane.showMessageDialog(this, "No se puede eliminar: la mascota tiene citas registradas.\n"
                    + "Puede cambiar su estado a Inactivo.", "No permitido", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int r = JOptionPane.showConfirmDialog(this, "¿Eliminar a " + m.getNombre() + "?", "Confirmar",
                JOptionPane.YES_NO_OPTION);
        if (r == JOptionPane.YES_OPTION && gMascotas.eliminar(m.getCodigo())) {
            JOptionPane.showMessageDialog(this, "Mascota eliminada.");
            cargarTabla();
            limpiar();
        }
    }

    private void calcularDosis() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una mascota de la tabla.");
            return;
        }
        if (!Utilitario.esDecimal(txtMgPorKg.getText()) || Double.parseDouble(txtMgPorKg.getText().trim()) <= 0) {
            JOptionPane.showMessageDialog(this, "Ingrese la dosis de referencia en mg por kg (número mayor a 0).");
            return;
        }
        Mascota m = gMascotas.getMascota(gMascotas.buscarPorCodigo(modelo.getValueAt(fila, 0).toString()));
        double dosis = m.calcularDosis(Double.parseDouble(txtMgPorKg.getText().trim()));   // polimorfismo
        JOptionPane.showMessageDialog(this, m.getDetalle() + "\n\nDosis sugerida: " + dosis + " mg",
                "Dosis sugerida (" + m.getEspecie() + ")", JOptionPane.INFORMATION_MESSAGE);
    }

    private void limpiar() {
        txtCodigo.setText(gMascotas.verSiguienteCodigo());
        txtNombre.setText("");
        txtRaza.setText("");
        txtFechaNac.setText("");
        txtPeso.setText("");
        cboEstado.setSelectedIndex(0);
        cboSexo.setSelectedIndex(0);
        cboTipo.setEnabled(true);
        cboTipo.setSelectedIndex(0);
        cboTamano.setSelectedIndex(0);
        chkOpcion.setSelected(false);
        btnRegistrar.setEnabled(true);
        tabla.clearSelection();
        actualizarCamposTipo();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlFondo = new javax.swing.JPanel();
        pnlNorte = new javax.swing.JPanel();
        pnlDatos = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        cboDueno = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        txtCodigo = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        cboTipo = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        txtRaza = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        cboSexo = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        txtFechaNac = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        txtPeso = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        cboEstado = new javax.swing.JComboBox<>();
        lblCaracteristica = new javax.swing.JLabel();
        pnlEspecifico = new javax.swing.JPanel();
        cboTamano = new javax.swing.JComboBox<>();
        chkOpcion = new javax.swing.JCheckBox();
        pnlDosis = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        txtMgPorKg = new javax.swing.JTextField();
        btnDosis = new javax.swing.JButton();
        scrollTabla = new javax.swing.JScrollPane();
        tabla = new javax.swing.JTable();
        pnlBotones = new javax.swing.JPanel();
        btnRegistrar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Gestión de mascotas");
        getContentPane().setLayout(new java.awt.BorderLayout());

        pnlFondo.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        pnlFondo.setLayout(new java.awt.BorderLayout(8, 8));

        pnlNorte.setLayout(new java.awt.BorderLayout(5, 5));

        pnlDatos.setBorder(javax.swing.BorderFactory.createTitledBorder("Datos de la mascota"));
        pnlDatos.setLayout(new java.awt.GridLayout(5, 4, 8, 6));

        jLabel1.setText("Dueño (cliente):");
        pnlDatos.add(jLabel1);

        cboDueno.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {  }));
        pnlDatos.add(cboDueno);

        jLabel2.setText("Código:");
        pnlDatos.add(jLabel2);

        txtCodigo.setEditable(false);
        pnlDatos.add(txtCodigo);

        jLabel3.setText("Nombre:");
        pnlDatos.add(jLabel3);

        pnlDatos.add(txtNombre);

        jLabel4.setText("Tipo de mascota:");
        pnlDatos.add(jLabel4);

        cboTipo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Perro", "Gato", "Ave" }));
        cboTipo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboTipoActionPerformed(evt);
            }
        });
        pnlDatos.add(cboTipo);

        jLabel5.setText("Raza:");
        pnlDatos.add(jLabel5);

        pnlDatos.add(txtRaza);

        jLabel6.setText("Sexo:");
        pnlDatos.add(jLabel6);

        cboSexo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Macho", "Hembra" }));
        pnlDatos.add(cboSexo);

        jLabel7.setText("Fecha nac. (dd/mm/aaaa):");
        pnlDatos.add(jLabel7);

        pnlDatos.add(txtFechaNac);

        jLabel8.setText("Peso (kg):");
        pnlDatos.add(jLabel8);

        pnlDatos.add(txtPeso);

        jLabel9.setText("Estado:");
        pnlDatos.add(jLabel9);

        cboEstado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Activo", "Inactivo" }));
        pnlDatos.add(cboEstado);

        lblCaracteristica.setText("Tamaño:");
        pnlDatos.add(lblCaracteristica);

        pnlEspecifico.setLayout(new java.awt.GridLayout(1, 2, 5, 0));

        cboTamano.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Pequeño", "Mediano", "Grande" }));
        pnlEspecifico.add(cboTamano);

        chkOpcion.setText("Esterilizado");
        pnlEspecifico.add(chkOpcion);
        pnlDatos.add(pnlEspecifico);
        pnlNorte.add(pnlDatos, java.awt.BorderLayout.CENTER);

        pnlDosis.setBorder(javax.swing.BorderFactory.createTitledBorder("Dosis sugerida de la mascota seleccionada"));
        pnlDosis.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));

        jLabel10.setText("Dosis del medicamento (mg por kg):");
        pnlDosis.add(jLabel10);

        txtMgPorKg.setColumns(6);
        pnlDosis.add(txtMgPorKg);

        btnDosis.setText("Calcular dosis");
        btnDosis.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDosisActionPerformed(evt);
            }
        });
        pnlDosis.add(btnDosis);
        pnlNorte.add(pnlDosis, java.awt.BorderLayout.SOUTH);
        pnlFondo.add(pnlNorte, java.awt.BorderLayout.NORTH);

        scrollTabla.setPreferredSize(new java.awt.Dimension(1030, 230));

        tabla.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código", "Nombre", "Especie", "Raza", "Sexo", "Nacimiento", "Edad", "Peso (kg)", "Dato propio", "Estado", "Dueño"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false, false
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

        btnActualizar.setText("Actualizar listas");
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });
        pnlBotones.add(btnActualizar);
        pnlFondo.add(pnlBotones, java.awt.BorderLayout.SOUTH);
        getContentPane().add(pnlFondo, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cboTipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboTipoActionPerformed
        actualizarCamposTipo();
    }//GEN-LAST:event_cboTipoActionPerformed

    private void btnDosisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDosisActionPerformed
        calcularDosis();
    }//GEN-LAST:event_btnDosisActionPerformed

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

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        cargarDuenos();
        cargarTabla();
    }//GEN-LAST:event_btnActualizarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnDosis;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnModificar;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JComboBox<String> cboDueno;
    private javax.swing.JComboBox<String> cboEstado;
    private javax.swing.JComboBox<String> cboSexo;
    private javax.swing.JComboBox<String> cboTamano;
    private javax.swing.JComboBox<String> cboTipo;
    private javax.swing.JCheckBox chkOpcion;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JLabel lblCaracteristica;
    private javax.swing.JPanel pnlBotones;
    private javax.swing.JPanel pnlDatos;
    private javax.swing.JPanel pnlDosis;
    private javax.swing.JPanel pnlEspecifico;
    private javax.swing.JPanel pnlFondo;
    private javax.swing.JPanel pnlNorte;
    private javax.swing.JScrollPane scrollTabla;
    private javax.swing.JTable tabla;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextField txtFechaNac;
    private javax.swing.JTextField txtMgPorKg;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtPeso;
    private javax.swing.JTextField txtRaza;
    // End of variables declaration//GEN-END:variables
}
