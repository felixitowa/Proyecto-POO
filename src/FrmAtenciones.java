import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 * Atención veterinaria (RF06, RF07 y RF08): el veterinario inicia la atención de una cita,
 * registra diagnóstico, observaciones, tratamiento y medicamentos, y la finaliza
 * generando automáticamente la boleta o factura.
 */
public class FrmAtenciones extends javax.swing.JFrame {

    private Clinica clinica;
    private GestionAtenciones gAtenciones;
    private Veterinario veterinario;
    private boolean esVeterinario;
    private Cita[] citas;
    private int filaCita;      // posición de la cita elegida en el arreglo citas (-1 = ninguna)
    private int posAtencion;   // posición de su atención en GestionAtenciones (-1 = sin iniciar)
    private DefaultTableModel modeloCitas;
    private DefaultTableModel modeloMed;

    public FrmAtenciones(Clinica clinica) {
        initComponents();
        this.clinica = clinica;
        this.gAtenciones = clinica.getGAtenciones();
        modeloCitas = (DefaultTableModel) tablaCitas.getModel();
        modeloMed = (DefaultTableModel) tablaMed.getModel();
        GestionEmpleados ge = clinica.getGEmpleados();
        int p = ge.buscarVeterinario(clinica.getUsuarioActual().getDni());
        esVeterinario = p != -1;
        if (esVeterinario) {
            veterinario = ge.getVeterinario(p);
            setTitle("Atención veterinaria - Dr(a). " + veterinario.getNombreCompleto());
        }
        actualizarCamposFactura();
        cargarCitas();
        cargarMedicamentos();
    }

    // ================================================================ carga de datos
    private void cargarCitas() {
        if (esVeterinario) {
            citas = clinica.getGCitas().listarPendientesPorVeterinario(veterinario);
        } else {
            citas = new Cita[0];
        }
        modeloCitas.setNumRows(0);
        for (int i = 0; i < citas.length; i++) {
            Cita c = citas[i];
            Mascota m = c.getMascota();
            Object[] fila = {c.getNumero(), c.getFecha().toString(), c.getHora().toString(), m.getNombre(),
                m.getEspecie(), m.getPeso(), m.getDueno().getNombreCompleto(), c.getServicio().getNombre(),
                c.getEstado()};
            modeloCitas.addRow(fila);
        }
        filaCita = -1;
        posAtencion = -1;
        mostrarAtencion();
    }

    private void cargarMedicamentos() {
        GestionMedicamentos gm = clinica.getGMedicamentos();
        Fecha hoy = clinica.getFechaHoy();
        int seleccion = cboMedicamento.getSelectedIndex();
        cboMedicamento.removeAllItems();
        for (int i = 0; i < gm.getNumMed(); i++) {
            Medicamento m = gm.getMedicamento(i);
            String aviso = "";
            if (m.estaVencido(hoy)) {
                aviso = " [VENCIDO]";
            }
            cboMedicamento.addItem(m.getCodigo() + " - " + m.getNombre() + " (stock " + m.getStock() + ")" + aviso);
        }
        if (seleccion != -1 && seleccion < cboMedicamento.getItemCount()) {
            cboMedicamento.setSelectedIndex(seleccion);
        }
    }

    private void cargarTablaMedicamentos() {
        modeloMed.setNumRows(0);
        if (posAtencion == -1) {
            return;
        }
        AtencionVeterinaria a = gAtenciones.getAtencion(posAtencion);
        for (int i = 0; i < a.getNumMed(); i++) {
            DetalleMedicamento d = a.getDetalleMedicamento(i);
            Object[] fila = {d.getMedicamento().getNombre(), d.getCantidad(),
                Utilitario.formatoMoneda(d.getMedicamento().getPrecioUnitario()),
                Utilitario.formatoMoneda(d.calcularSubtotal())};
            modeloMed.addRow(fila);
        }
    }

    // ================================================================ selección
    private void seleccionarCita() {
        int fila = tablaCitas.getSelectedRow();
        if (fila == -1) {
            return;
        }
        filaCita = fila;
        posAtencion = gAtenciones.buscarPorCita(citas[filaCita]);
        mostrarAtencion();
    }

    private void mostrarAtencion() {
        boolean hayCita = filaCita != -1;
        boolean enCurso = false;
        if (!hayCita) {
            lblSeleccion.setText("Seleccione una cita de la tabla.");
        } else {
            String estado = "sin iniciar";
            if (posAtencion != -1) {
                estado = gAtenciones.getAtencion(posAtencion).getEstado();
            }
            lblSeleccion.setText("Cita N° " + citas[filaCita].getNumero() + " - "
                    + citas[filaCita].getMascota().getDetalle() + "   |   Atención: " + estado);
        }
        if (posAtencion != -1) {
            AtencionVeterinaria a = gAtenciones.getAtencion(posAtencion);
            txtDiagnostico.setText(a.getDiagnostico());
            txtObservaciones.setText(a.getObservaciones());
            txtTratamiento.setText(a.getTratamiento());
            enCurso = a.esModificable();
        } else {
            txtDiagnostico.setText("");
            txtObservaciones.setText("");
            txtTratamiento.setText("");
        }
        cargarTablaMedicamentos();
        btnIniciar.setEnabled(hayCita && posAtencion == -1);
        btnGuardar.setEnabled(enCurso);
        btnAgregarMed.setEnabled(enCurso);
        btnFinalizar.setEnabled(enCurso);
        btnCancelar.setEnabled(enCurso);
        btnHistorial.setEnabled(posAtencion != -1);
        btnDosis.setEnabled(hayCita);
        txtDiagnostico.setEditable(enCurso);
        txtObservaciones.setEditable(enCurso);
        txtTratamiento.setEditable(enCurso);
    }

    private void actualizarCamposFactura() {
        txtRuc.setEnabled(rbFactura.isSelected());
        txtRazon.setEnabled(rbFactura.isSelected());
    }

    // ================================================================ acciones
    private void iniciar() {
        Cita cita = citas[filaCita];
        if (!cita.getFecha().esIgualA(clinica.getFechaHoy())) {
            JOptionPane.showMessageDialog(this, "Solo se pueden atender las citas de hoy (" + clinica.getFechaHoy()
                    + ").\nEsta cita es para el " + cita.getFecha() + ".", "No permitido",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!gAtenciones.iniciarAtencion(cita)) {
            JOptionPane.showMessageDialog(this, "No se pudo iniciar la atención (la cita debe estar Programada).");
            return;
        }
        int fila = filaCita;
        cargarCitas();
        filaCita = fila;
        posAtencion = gAtenciones.buscarPorCita(cita);
        tablaCitas.setRowSelectionInterval(fila, fila);
        mostrarAtencion();
        JOptionPane.showMessageDialog(this, "Atención iniciada. Estado: " + gAtenciones.getAtencion(posAtencion).getEstado());
    }

    private boolean guardarDiagnostico(boolean mostrarMensaje) {
        if (Utilitario.estaVacio(txtDiagnostico.getText())) {
            JOptionPane.showMessageDialog(this, "El diagnóstico es obligatorio.", "Validación",
                    JOptionPane.WARNING_MESSAGE);
            return false;
        }
        boolean ok = gAtenciones.getAtencion(posAtencion).registrarDiagnostico(txtDiagnostico.getText(),
                txtObservaciones.getText(), txtTratamiento.getText());
        if (!ok) {
            JOptionPane.showMessageDialog(this, "La atención ya no se puede modificar.", "No permitido",
                    JOptionPane.WARNING_MESSAGE);
        } else if (mostrarMensaje) {
            JOptionPane.showMessageDialog(this, "Diagnóstico, observaciones y tratamiento guardados.");
        }
        return ok;
    }

    /** Busca el medicamento elegido en el combo por su código; -1 si no hay ninguno. */
    private int medicamentoSeleccionado() {
        if (cboMedicamento.getSelectedIndex() == -1) {
            return -1;
        }
        String codigo = cboMedicamento.getSelectedItem().toString().split(" - ")[0];
        return clinica.getGMedicamentos().buscarPorCodigo(codigo);
    }

    private void agregarMedicamento() {
        int pm = medicamentoSeleccionado();
        if (pm == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un medicamento.");
            return;
        }
        if (!Utilitario.esEntero(txtCantidad.getText())) {
            JOptionPane.showMessageDialog(this, "La cantidad debe ser un número entero.");
            return;
        }
        int cantidad = Integer.parseInt(txtCantidad.getText().trim());
        String resultado = gAtenciones.getAtencion(posAtencion).agregarMedicamento(
                clinica.getGMedicamentos().getMedicamento(pm), cantidad, clinica.getFechaHoy());
        if (resultado.equals("OK")) {
            cargarTablaMedicamentos();
            cargarMedicamentos();   // se actualiza el stock mostrado
        } else {
            JOptionPane.showMessageDialog(this, resultado, "No se pudo agregar", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void mostrarDosis() {
        int pm = medicamentoSeleccionado();
        if (pm == -1) {
            return;
        }
        Medicamento med = clinica.getGMedicamentos().getMedicamento(pm);
        Mascota m = citas[filaCita].getMascota();
        double dosis = m.calcularDosis(med.getMgPorKg());   // polimorfismo: Perro, Gato o Ave
        JOptionPane.showMessageDialog(this, "Mascota: " + m.getDetalle() + "\nMedicamento: " + med.getNombre()
                + " (" + med.getMgPorKg() + " mg/kg)\n\nDosis sugerida para un " + m.getEspecie().toLowerCase()
                + ": " + dosis + " mg", "Dosis sugerida", JOptionPane.INFORMATION_MESSAGE);
    }

    private void finalizar() {
        if (!guardarDiagnostico(false)) {
            return;
        }
        String tipo = "Boleta";
        if (rbFactura.isSelected()) {
            tipo = "Factura";
        }
        int r = JOptionPane.showConfirmDialog(this, "Al finalizar, la atención ya no podrá modificarse y se "
                + "emitirá la " + tipo.toLowerCase() + ".\n¿Desea continuar?", "Finalizar atención",
                JOptionPane.YES_NO_OPTION);
        if (r != JOptionPane.YES_OPTION) {
            return;
        }
        AtencionVeterinaria a = gAtenciones.getAtencion(posAtencion);
        String resultado = clinica.finalizarAtencion(a, tipo, txtRuc.getText(), txtRazon.getText());
        if (!resultado.equals("OK")) {
            JOptionPane.showMessageDialog(this, resultado, "No se pudo finalizar", JOptionPane.WARNING_MESSAGE);
            return;
        }
        GestionComprobantes gc = clinica.getGComprobantes();
        Comprobante comprobante = gc.getComprobante(gc.buscarPorAtencion(a));
        JOptionPane.showMessageDialog(this, comprobante.getDetalle(), comprobante.getTipo() + " generada automáticamente",
                JOptionPane.INFORMATION_MESSAGE);
        txtRuc.setText("");
        txtRazon.setText("");
        rbBoleta.setSelected(true);
        actualizarCamposFactura();
        cargarCitas();
    }

    private void cancelar() {
        int r = JOptionPane.showConfirmDialog(this, "¿Cancelar la atención? La cita quedará cancelada.",
                "Cancelar atención", JOptionPane.YES_NO_OPTION);
        if (r == JOptionPane.YES_OPTION && gAtenciones.getAtencion(posAtencion).cancelar()) {
            JOptionPane.showMessageDialog(this, "Atención cancelada.");
            cargarCitas();
        }
    }

    private void verHistorial() {
        AtencionVeterinaria a = gAtenciones.getAtencion(posAtencion);
        String texto = "Historial de estados de la atención N° " + a.getCodigo() + ":\n\n";
        for (int i = 0; i < a.getNumCambios(); i++) {
            texto += (i + 1) + ". " + a.getCambio(i).getDetalle() + "\n";
        }
        JOptionPane.showMessageDialog(this, texto, "Historial de cambios de estado", JOptionPane.INFORMATION_MESSAGE);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        grupoComprobante = new javax.swing.ButtonGroup();
        pnlFondo = new javax.swing.JPanel();
        pnlCitas = new javax.swing.JPanel();
        scrollCitas = new javax.swing.JScrollPane();
        tablaCitas = new javax.swing.JTable();
        lblSeleccion = new javax.swing.JLabel();
        pnlCentro = new javax.swing.JPanel();
        pnlDiagnostico = new javax.swing.JPanel();
        scrollDiagnostico = new javax.swing.JScrollPane();
        txtDiagnostico = new javax.swing.JTextArea();
        scrollObservaciones = new javax.swing.JScrollPane();
        txtObservaciones = new javax.swing.JTextArea();
        scrollTratamiento = new javax.swing.JScrollPane();
        txtTratamiento = new javax.swing.JTextArea();
        pnlMedicamentos = new javax.swing.JPanel();
        pnlAgregar = new javax.swing.JPanel();
        pnlFila1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        cboMedicamento = new javax.swing.JComboBox<>();
        pnlFila2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        txtCantidad = new javax.swing.JTextField();
        btnDosis = new javax.swing.JButton();
        btnAgregarMed = new javax.swing.JButton();
        scrollMed = new javax.swing.JScrollPane();
        tablaMed = new javax.swing.JTable();
        pnlSur = new javax.swing.JPanel();
        pnlComprobante = new javax.swing.JPanel();
        rbBoleta = new javax.swing.JRadioButton();
        rbFactura = new javax.swing.JRadioButton();
        jLabel3 = new javax.swing.JLabel();
        txtRuc = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtRazon = new javax.swing.JTextField();
        pnlBotones = new javax.swing.JPanel();
        btnIniciar = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();
        btnFinalizar = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        btnHistorial = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Atención veterinaria");
        getContentPane().setLayout(new java.awt.BorderLayout());

        pnlFondo.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        pnlFondo.setLayout(new java.awt.BorderLayout(8, 8));

        pnlCitas.setBorder(javax.swing.BorderFactory.createTitledBorder("Mis citas pendientes"));
        pnlCitas.setLayout(new java.awt.BorderLayout(5, 5));

        scrollCitas.setPreferredSize(new java.awt.Dimension(1050, 150));

        tablaCitas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "N° cita", "Fecha", "Hora", "Mascota", "Especie", "Peso (kg)", "Dueño", "Servicio", "Estado"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tablaCitas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablaCitasMouseClicked(evt);
            }
        });
        scrollCitas.setViewportView(tablaCitas);
        pnlCitas.add(scrollCitas, java.awt.BorderLayout.CENTER);

        lblSeleccion.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblSeleccion.setText("Seleccione una cita de la tabla.");
        pnlCitas.add(lblSeleccion, java.awt.BorderLayout.SOUTH);
        pnlFondo.add(pnlCitas, java.awt.BorderLayout.NORTH);

        pnlCentro.setLayout(new java.awt.GridLayout(1, 2, 8, 8));

        pnlDiagnostico.setLayout(new java.awt.GridLayout(3, 1, 5, 5));

        scrollDiagnostico.setBorder(javax.swing.BorderFactory.createTitledBorder("Diagnóstico (obligatorio)"));

        txtDiagnostico.setColumns(25);
        txtDiagnostico.setLineWrap(true);
        txtDiagnostico.setRows(3);
        txtDiagnostico.setWrapStyleWord(true);
        scrollDiagnostico.setViewportView(txtDiagnostico);
        pnlDiagnostico.add(scrollDiagnostico);

        scrollObservaciones.setBorder(javax.swing.BorderFactory.createTitledBorder("Observaciones"));

        txtObservaciones.setColumns(25);
        txtObservaciones.setLineWrap(true);
        txtObservaciones.setRows(3);
        txtObservaciones.setWrapStyleWord(true);
        scrollObservaciones.setViewportView(txtObservaciones);
        pnlDiagnostico.add(scrollObservaciones);

        scrollTratamiento.setBorder(javax.swing.BorderFactory.createTitledBorder("Tratamiento"));

        txtTratamiento.setColumns(25);
        txtTratamiento.setLineWrap(true);
        txtTratamiento.setRows(3);
        txtTratamiento.setWrapStyleWord(true);
        scrollTratamiento.setViewportView(txtTratamiento);
        pnlDiagnostico.add(scrollTratamiento);
        pnlCentro.add(pnlDiagnostico);

        pnlMedicamentos.setBorder(javax.swing.BorderFactory.createTitledBorder("Medicamentos suministrados"));
        pnlMedicamentos.setLayout(new java.awt.BorderLayout(5, 5));

        pnlAgregar.setLayout(new java.awt.GridLayout(2, 1, 0, 0));

        pnlFila1.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));

        jLabel1.setText("Medicamento:");
        pnlFila1.add(jLabel1);

        cboMedicamento.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {  }));
        pnlFila1.add(cboMedicamento);
        pnlAgregar.add(pnlFila1);

        pnlFila2.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));

        jLabel2.setText("Cantidad:");
        pnlFila2.add(jLabel2);

        txtCantidad.setColumns(4);
        txtCantidad.setText("1");
        pnlFila2.add(txtCantidad);

        btnDosis.setText("Dosis sugerida");
        btnDosis.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDosisActionPerformed(evt);
            }
        });
        pnlFila2.add(btnDosis);

        btnAgregarMed.setText("Agregar");
        btnAgregarMed.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarMedActionPerformed(evt);
            }
        });
        pnlFila2.add(btnAgregarMed);
        pnlAgregar.add(pnlFila2);
        pnlMedicamentos.add(pnlAgregar, java.awt.BorderLayout.NORTH);

        scrollMed.setPreferredSize(new java.awt.Dimension(500, 200));

        tablaMed.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Medicamento", "Cantidad", "Precio unit.", "Subtotal"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollMed.setViewportView(tablaMed);
        pnlMedicamentos.add(scrollMed, java.awt.BorderLayout.CENTER);
        pnlCentro.add(pnlMedicamentos);
        pnlFondo.add(pnlCentro, java.awt.BorderLayout.CENTER);

        pnlSur.setLayout(new java.awt.BorderLayout(5, 5));

        pnlComprobante.setBorder(javax.swing.BorderFactory.createTitledBorder("Comprobante a emitir al finalizar"));
        pnlComprobante.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));

        rbBoleta.setSelected(true);
        rbBoleta.setText("Boleta");
        grupoComprobante.add(rbBoleta);
        rbBoleta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbBoletaActionPerformed(evt);
            }
        });
        pnlComprobante.add(rbBoleta);

        rbFactura.setText("Factura");
        grupoComprobante.add(rbFactura);
        rbFactura.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbFacturaActionPerformed(evt);
            }
        });
        pnlComprobante.add(rbFactura);

        jLabel3.setText("   RUC:");
        pnlComprobante.add(jLabel3);

        txtRuc.setColumns(11);
        pnlComprobante.add(txtRuc);

        jLabel4.setText("Razón social:");
        pnlComprobante.add(jLabel4);

        txtRazon.setColumns(20);
        pnlComprobante.add(txtRazon);
        pnlSur.add(pnlComprobante, java.awt.BorderLayout.NORTH);

        pnlBotones.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER));

        btnIniciar.setText("Iniciar atención");
        btnIniciar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIniciarActionPerformed(evt);
            }
        });
        pnlBotones.add(btnIniciar);

        btnGuardar.setText("Guardar diagnóstico");
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });
        pnlBotones.add(btnGuardar);

        btnFinalizar.setText("Finalizar y facturar");
        btnFinalizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFinalizarActionPerformed(evt);
            }
        });
        pnlBotones.add(btnFinalizar);

        btnCancelar.setText("Cancelar atención");
        btnCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelarActionPerformed(evt);
            }
        });
        pnlBotones.add(btnCancelar);

        btnHistorial.setText("Ver historial");
        btnHistorial.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHistorialActionPerformed(evt);
            }
        });
        pnlBotones.add(btnHistorial);

        btnActualizar.setText("Actualizar");
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });
        pnlBotones.add(btnActualizar);
        pnlSur.add(pnlBotones, java.awt.BorderLayout.SOUTH);
        pnlFondo.add(pnlSur, java.awt.BorderLayout.SOUTH);
        getContentPane().add(pnlFondo, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void tablaCitasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablaCitasMouseClicked
        seleccionarCita();
    }//GEN-LAST:event_tablaCitasMouseClicked

    private void btnDosisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDosisActionPerformed
        mostrarDosis();
    }//GEN-LAST:event_btnDosisActionPerformed

    private void btnAgregarMedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarMedActionPerformed
        agregarMedicamento();
    }//GEN-LAST:event_btnAgregarMedActionPerformed

    private void rbBoletaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbBoletaActionPerformed
        actualizarCamposFactura();
    }//GEN-LAST:event_rbBoletaActionPerformed

    private void rbFacturaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbFacturaActionPerformed
        actualizarCamposFactura();
    }//GEN-LAST:event_rbFacturaActionPerformed

    private void btnIniciarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIniciarActionPerformed
        iniciar();
    }//GEN-LAST:event_btnIniciarActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        guardarDiagnostico(true);
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnFinalizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFinalizarActionPerformed
        finalizar();
    }//GEN-LAST:event_btnFinalizarActionPerformed

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        cancelar();
    }//GEN-LAST:event_btnCancelarActionPerformed

    private void btnHistorialActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHistorialActionPerformed
        verHistorial();
    }//GEN-LAST:event_btnHistorialActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        cargarCitas();
        cargarMedicamentos();
    }//GEN-LAST:event_btnActualizarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnAgregarMed;
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnDosis;
    private javax.swing.JButton btnFinalizar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnHistorial;
    private javax.swing.JButton btnIniciar;
    private javax.swing.JComboBox<String> cboMedicamento;
    private javax.swing.ButtonGroup grupoComprobante;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel lblSeleccion;
    private javax.swing.JPanel pnlAgregar;
    private javax.swing.JPanel pnlBotones;
    private javax.swing.JPanel pnlCentro;
    private javax.swing.JPanel pnlCitas;
    private javax.swing.JPanel pnlComprobante;
    private javax.swing.JPanel pnlDiagnostico;
    private javax.swing.JPanel pnlFila1;
    private javax.swing.JPanel pnlFila2;
    private javax.swing.JPanel pnlFondo;
    private javax.swing.JPanel pnlMedicamentos;
    private javax.swing.JPanel pnlSur;
    private javax.swing.JRadioButton rbBoleta;
    private javax.swing.JRadioButton rbFactura;
    private javax.swing.JScrollPane scrollCitas;
    private javax.swing.JScrollPane scrollDiagnostico;
    private javax.swing.JScrollPane scrollMed;
    private javax.swing.JScrollPane scrollObservaciones;
    private javax.swing.JScrollPane scrollTratamiento;
    private javax.swing.JTable tablaCitas;
    private javax.swing.JTable tablaMed;
    private javax.swing.JTextField txtCantidad;
    private javax.swing.JTextArea txtDiagnostico;
    private javax.swing.JTextArea txtObservaciones;
    private javax.swing.JTextField txtRazon;
    private javax.swing.JTextField txtRuc;
    private javax.swing.JTextArea txtTratamiento;
    // End of variables declaration//GEN-END:variables
}
