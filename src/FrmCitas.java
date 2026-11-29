import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 * Programación de citas (RF05). La cita se guarda como "Programada"
 * o se rechaza indicando claramente la causa.
 */
public class FrmCitas extends javax.swing.JFrame {

    private Clinica clinica;
    private GestionCitas gCitas;
    private DefaultTableModel modelo;

    public FrmCitas(Clinica clinica) {
        initComponents();
        this.clinica = clinica;
        this.gCitas = clinica.getGCitas();
        modelo = (DefaultTableModel) tabla.getModel();
        txtFecha.setText(clinica.getFechaHoy().toString());
        cargarListas();
        cargarTabla();
    }

    private void cargarListas() {
        cboMascota.removeAllItems();
        GestionMascotas gm = clinica.getGMascotas();
        for (int i = 0; i < gm.getNumMas(); i++) {
            Mascota m = gm.getMascota(i);
            cboMascota.addItem(m.getCodigo() + " - " + m.getNombre() + " (" + m.getEspecie() + ", dueño: "
                    + m.getDueno().getNombreCompleto() + ")");
        }
        cboVeterinario.removeAllItems();
        GestionEmpleados ge = clinica.getGEmpleados();
        for (int i = 0; i < ge.getNumVet(); i++) {
            Veterinario v = ge.getVeterinario(i);
            String aviso = "";
            if (!v.isDisponible()) {
                aviso = " (NO DISPONIBLE)";
            }
            cboVeterinario.addItem(v.getDni() + " - " + v.getNombreCompleto() + " - " + v.getEspecialidad() + aviso);
        }
        cboServicio.removeAllItems();
        GestionServicios gs = clinica.getGServicios();
        for (int i = 0; i < gs.getNumServ(); i++) {
            Servicio s = gs.getServicio(i);
            cboServicio.addItem(s.getCodigo() + " - " + s.getNombre() + " (" + s.getDuracionMin() + " min)");
        }
    }

    private void cargarTabla() {
        modelo.setNumRows(0);
        for (int i = 0; i < gCitas.getNumCitas(); i++) {
            Cita c = gCitas.getCita(i);
            Object[] fila = {c.getNumero(), c.getFecha().toString(), c.getHora().toString(),
                c.getHoraFin().toString(), c.getMascota().getNombre(), c.getMascota().getDueno().getNombreCompleto(),
                c.getVeterinario().getNombreCompleto(), c.getServicio().getNombre(), c.getEstado()};
            modelo.addRow(fila);
        }
    }

    /** Obtiene el código que está al inicio del texto del combo ("M001 - Firulais ..."). */
    private String codigoDe(javax.swing.JComboBox<String> combo) {
        return combo.getSelectedItem().toString().split(" - ")[0];
    }

    private void registrar() {
        if (cboMascota.getSelectedIndex() == -1 || cboVeterinario.getSelectedIndex() == -1
                || cboServicio.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(this, "Debe haber mascotas, veterinarios y servicios registrados.",
                    "Datos incompletos", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Fecha fecha = new Fecha(txtFecha.getText());
        Hora hora = new Hora(txtHora.getText());
        if (!fecha.esValida() || !hora.esValida()) {
            JOptionPane.showMessageDialog(this, "Ingrese una fecha (dd/mm/aaaa) y una hora (hh:mm) válidas.",
                    "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int pm = clinica.getGMascotas().buscarPorCodigo(codigoDe(cboMascota));
        int pv = clinica.getGEmpleados().buscarVeterinario(codigoDe(cboVeterinario));
        int ps = clinica.getGServicios().buscarPorCodigo(codigoDe(cboServicio));
        if (pm == -1 || pv == -1 || ps == -1) {
            JOptionPane.showMessageDialog(this, "La mascota, el veterinario o el servicio ya no existe.\n"
                    + "Pulse 'Actualizar listas'.", "Datos desactualizados", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Cita cita = new Cita(clinica.getGMascotas().getMascota(pm), clinica.getGEmpleados().getVeterinario(pv),
                clinica.getGServicios().getServicio(ps), fecha, hora);
        String resultado = gCitas.registrar(cita, clinica.getFechaHoy());
        if (resultado.equals("OK")) {
            JOptionPane.showMessageDialog(this, "Cita registrada con estado Programada.\n\n" + cita.getDetalle(),
                    "Cita registrada", JOptionPane.INFORMATION_MESSAGE);
            cargarTabla();
        } else {
            JOptionPane.showMessageDialog(this, "La cita fue rechazada.\nCausa: " + resultado,
                    "Cita rechazada", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cancelar() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una cita de la tabla.");
            return;
        }
        int numero = Integer.parseInt(modelo.getValueAt(fila, 0).toString());
        int r = JOptionPane.showConfirmDialog(this, "¿Cancelar la cita N° " + numero + "?", "Confirmar",
                JOptionPane.YES_NO_OPTION);
        if (r != JOptionPane.YES_OPTION) {
            return;
        }
        if (gCitas.cancelar(numero)) {
            JOptionPane.showMessageDialog(this, "Cita cancelada.");
            cargarTabla();
        } else {
            JOptionPane.showMessageDialog(this, "Solo se pueden cancelar citas en estado Programada.",
                    "No permitido", JOptionPane.WARNING_MESSAGE);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlFondo = new javax.swing.JPanel();
        pnlDatos = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        cboMascota = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        txtFecha = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        cboVeterinario = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        txtHora = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        cboServicio = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();
        btnRegistrar = new javax.swing.JButton();
        scrollTabla = new javax.swing.JScrollPane();
        tabla = new javax.swing.JTable();
        pnlBotones = new javax.swing.JPanel();
        btnCancelar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Programación de citas");
        getContentPane().setLayout(new java.awt.BorderLayout());

        pnlFondo.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        pnlFondo.setLayout(new java.awt.BorderLayout(8, 8));

        pnlDatos.setBorder(javax.swing.BorderFactory.createTitledBorder("Nueva cita   (horario de atención: 08:00 a 20:00)"));
        pnlDatos.setLayout(new java.awt.GridLayout(3, 4, 8, 6));

        jLabel1.setText("Mascota:");
        pnlDatos.add(jLabel1);

        cboMascota.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {  }));
        pnlDatos.add(cboMascota);

        jLabel2.setText("Fecha (dd/mm/aaaa):");
        pnlDatos.add(jLabel2);

        pnlDatos.add(txtFecha);

        jLabel3.setText("Veterinario:");
        pnlDatos.add(jLabel3);

        cboVeterinario.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {  }));
        pnlDatos.add(cboVeterinario);

        jLabel4.setText("Hora (hh:mm):");
        pnlDatos.add(jLabel4);

        txtHora.setText("09:00");
        pnlDatos.add(txtHora);

        jLabel5.setText("Servicio solicitado:");
        pnlDatos.add(jLabel5);

        cboServicio.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {  }));
        pnlDatos.add(cboServicio);

        jLabel6.setText("");
        pnlDatos.add(jLabel6);

        btnRegistrar.setText("Registrar cita");
        btnRegistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarActionPerformed(evt);
            }
        });
        pnlDatos.add(btnRegistrar);
        pnlFondo.add(pnlDatos, java.awt.BorderLayout.NORTH);

        scrollTabla.setPreferredSize(new java.awt.Dimension(1030, 280));

        tabla.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "N°", "Fecha", "Hora", "Fin", "Mascota", "Dueño", "Veterinario", "Servicio", "Estado"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollTabla.setViewportView(tabla);
        pnlFondo.add(scrollTabla, java.awt.BorderLayout.CENTER);

        pnlBotones.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER));

        btnCancelar.setText("Cancelar cita seleccionada");
        btnCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelarActionPerformed(evt);
            }
        });
        pnlBotones.add(btnCancelar);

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

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarActionPerformed
        registrar();
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        cancelar();
    }//GEN-LAST:event_btnCancelarActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        cargarListas();
        cargarTabla();
    }//GEN-LAST:event_btnActualizarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JComboBox<String> cboMascota;
    private javax.swing.JComboBox<String> cboServicio;
    private javax.swing.JComboBox<String> cboVeterinario;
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
    private javax.swing.JTextField txtFecha;
    private javax.swing.JTextField txtHora;
    // End of variables declaration//GEN-END:variables
}
