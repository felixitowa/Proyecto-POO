import javax.swing.JOptionPane;

/**
 * Ventana de inicio de sesión (RF11).
 */
public class FrmLogin extends javax.swing.JFrame {

    private Clinica clinica;

    public FrmLogin(Clinica clinica) {
        initComponents();
        this.clinica = clinica;
        txtFecha.setText(clinica.getFechaHoy().toString());
    }

    private void ingresar() {
        String usuario = txtUsuario.getText().trim();
        String contrasena = new String(txtContrasena.getPassword());
        if (Utilitario.estaVacio(usuario) || contrasena.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese su usuario y contraseña.",
                    "Datos incompletos", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Fecha fecha = new Fecha(txtFecha.getText());
        if (!fecha.esValida()) {
            JOptionPane.showMessageDialog(this, "La fecha de trabajo no es válida. Use el formato dd/mm/aaaa.",
                    "Fecha inválida", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!clinica.iniciarSesion(usuario, contrasena)) {
            JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos.",
                    "Acceso denegado", JOptionPane.ERROR_MESSAGE);
            txtContrasena.setText("");
            return;
        }
        clinica.setFechaHoy(fecha);
        FrmMenuPrincipal menu = new FrmMenuPrincipal(clinica);
        menu.setVisible(true);
        this.dispose();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlFondo = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        pnlDatos = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        txtUsuario = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtContrasena = new javax.swing.JPasswordField();
        jLabel4 = new javax.swing.JLabel();
        txtFecha = new javax.swing.JTextField();
        pnlBotones = new javax.swing.JPanel();
        btnIngresar = new javax.swing.JButton();
        btnSalir = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Patitas Felices - Iniciar sesión");
        getContentPane().setLayout(new java.awt.BorderLayout());

        pnlFondo.setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 20, 15, 20));
        pnlFondo.setLayout(new java.awt.BorderLayout(10, 10));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Clínica Veterinaria \"Patitas Felices\"");
        pnlFondo.add(jLabel1, java.awt.BorderLayout.NORTH);

        pnlDatos.setLayout(new java.awt.GridLayout(3, 2, 8, 8));

        jLabel2.setText("Usuario:");
        pnlDatos.add(jLabel2);

        txtUsuario.setColumns(15);
        pnlDatos.add(txtUsuario);

        jLabel3.setText("Contraseña:");
        pnlDatos.add(jLabel3);

        txtContrasena.setColumns(15);
        txtContrasena.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtContrasenaActionPerformed(evt);
            }
        });
        pnlDatos.add(txtContrasena);

        jLabel4.setText("Fecha de trabajo (dd/mm/aaaa):");
        pnlDatos.add(jLabel4);

        txtFecha.setColumns(10);
        pnlDatos.add(txtFecha);
        pnlFondo.add(pnlDatos, java.awt.BorderLayout.CENTER);

        pnlBotones.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER));

        btnIngresar.setText("Ingresar");
        btnIngresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIngresarActionPerformed(evt);
            }
        });
        pnlBotones.add(btnIngresar);

        btnSalir.setText("Salir");
        btnSalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalirActionPerformed(evt);
            }
        });
        pnlBotones.add(btnSalir);
        pnlFondo.add(pnlBotones, java.awt.BorderLayout.SOUTH);
        getContentPane().add(pnlFondo, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtContrasenaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtContrasenaActionPerformed
        ingresar();
    }//GEN-LAST:event_txtContrasenaActionPerformed

    private void btnIngresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIngresarActionPerformed
        ingresar();
    }//GEN-LAST:event_btnIngresarActionPerformed

    private void btnSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalirActionPerformed
        System.exit(0);
    }//GEN-LAST:event_btnSalirActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnIngresar;
    private javax.swing.JButton btnSalir;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel pnlBotones;
    private javax.swing.JPanel pnlDatos;
    private javax.swing.JPanel pnlFondo;
    private javax.swing.JPasswordField txtContrasena;
    private javax.swing.JTextField txtFecha;
    private javax.swing.JTextField txtUsuario;
    // End of variables declaration//GEN-END:variables
}
