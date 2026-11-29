import javax.swing.JOptionPane;

/**
 * Menú principal (RF11 y RF12): solo se muestran las opciones
 * permitidas para el rol del usuario que inició sesión.
 */
public class FrmMenuPrincipal extends javax.swing.JFrame {

    private Clinica clinica;
    private Empleado usuario;

    public FrmMenuPrincipal(Clinica clinica) {
        initComponents();
        this.clinica = clinica;
        this.usuario = clinica.getUsuarioActual();
        lblBienvenida.setText("Bienvenido(a), " + usuario.getNombreCompleto());
        lblDatos.setText("Rol: " + usuario.getRol() + "   |   Fecha de trabajo: " + clinica.getFechaHoy());
        aplicarPermisos();
    }

    /** Muestra solo los botones y opciones del menú que el rol puede usar (RF11). */
    private void aplicarPermisos() {
        boolean empleados = usuario.tienePermiso(Empleado.PERM_EMPLEADOS);
        boolean servicios = usuario.tienePermiso(Empleado.PERM_SERVICIOS);
        boolean medicamentos = usuario.tienePermiso(Empleado.PERM_MEDICAMENTOS);
        boolean reportes = usuario.tienePermiso(Empleado.PERM_REPORTES);
        boolean clientes = usuario.tienePermiso(Empleado.PERM_CLIENTES);
        boolean mascotas = usuario.tienePermiso(Empleado.PERM_MASCOTAS);
        boolean citas = usuario.tienePermiso(Empleado.PERM_CITAS);
        boolean comprobantes = usuario.tienePermiso(Empleado.PERM_COMPROBANTES);
        boolean atenciones = usuario.tienePermiso(Empleado.PERM_ATENCIONES);

        btnEmpleados.setVisible(empleados);
        itmEmpleados.setVisible(empleados);
        btnServicios.setVisible(servicios);
        itmServicios.setVisible(servicios);
        btnMedicamentos.setVisible(medicamentos);
        itmMedicamentos.setVisible(medicamentos);
        btnReportes.setVisible(reportes);
        itmReportes.setVisible(reportes);
        btnClientes.setVisible(clientes);
        itmClientes.setVisible(clientes);
        btnMascotas.setVisible(mascotas);
        itmMascotas.setVisible(mascotas);
        btnCitas.setVisible(citas);
        itmCitas.setVisible(citas);
        btnComprobantes.setVisible(comprobantes);
        itmComprobantes.setVisible(comprobantes);
        btnAtenciones.setVisible(atenciones);
        itmAtenciones.setVisible(atenciones);

        mnuAdministracion.setVisible(empleados || servicios || medicamentos || reportes);
        mnuRecepcion.setVisible(clientes || mascotas || citas || comprobantes);
        mnuVeterinaria.setVisible(atenciones);
    }

    private void abrirEmpleados() {
        FrmEmpleados ventana = new FrmEmpleados(clinica);
        ventana.setVisible(true);
    }

    private void abrirServicios() {
        FrmServicios ventana = new FrmServicios(clinica);
        ventana.setVisible(true);
    }

    private void abrirMedicamentos() {
        FrmMedicamentos ventana = new FrmMedicamentos(clinica);
        ventana.setVisible(true);
    }

    private void abrirReportes() {
        FrmReportes ventana = new FrmReportes(clinica);
        ventana.setVisible(true);
    }

    private void abrirClientes() {
        FrmClientes ventana = new FrmClientes(clinica);
        ventana.setVisible(true);
    }

    private void abrirMascotas() {
        FrmMascotas ventana = new FrmMascotas(clinica);
        ventana.setVisible(true);
    }

    private void abrirCitas() {
        FrmCitas ventana = new FrmCitas(clinica);
        ventana.setVisible(true);
    }

    private void abrirComprobantes() {
        FrmComprobantes ventana = new FrmComprobantes(clinica);
        ventana.setVisible(true);
    }

    private void abrirAtenciones() {
        FrmAtenciones ventana = new FrmAtenciones(clinica);
        ventana.setVisible(true);
    }

    private void cerrarSesion() {
        int r = JOptionPane.showConfirmDialog(this, "¿Desea cerrar la sesión?", "Cerrar sesión",
                JOptionPane.YES_NO_OPTION);
        if (r == JOptionPane.YES_OPTION) {
            FrmLogin login = new FrmLogin(clinica);
            login.setVisible(true);
            this.dispose();
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlFondo = new javax.swing.JPanel();
        pnlTitulo = new javax.swing.JPanel();
        lblBienvenida = new javax.swing.JLabel();
        lblDatos = new javax.swing.JLabel();
        pnlAccesos = new javax.swing.JPanel();
        btnEmpleados = new javax.swing.JButton();
        btnServicios = new javax.swing.JButton();
        btnMedicamentos = new javax.swing.JButton();
        btnReportes = new javax.swing.JButton();
        btnClientes = new javax.swing.JButton();
        btnMascotas = new javax.swing.JButton();
        btnCitas = new javax.swing.JButton();
        btnComprobantes = new javax.swing.JButton();
        btnAtenciones = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        barraMenu = new javax.swing.JMenuBar();
        mnuAdministracion = new javax.swing.JMenu();
        itmEmpleados = new javax.swing.JMenuItem();
        itmServicios = new javax.swing.JMenuItem();
        itmMedicamentos = new javax.swing.JMenuItem();
        itmReportes = new javax.swing.JMenuItem();
        mnuRecepcion = new javax.swing.JMenu();
        itmClientes = new javax.swing.JMenuItem();
        itmMascotas = new javax.swing.JMenuItem();
        itmCitas = new javax.swing.JMenuItem();
        itmComprobantes = new javax.swing.JMenuItem();
        mnuVeterinaria = new javax.swing.JMenu();
        itmAtenciones = new javax.swing.JMenuItem();
        mnuSesion = new javax.swing.JMenu();
        itmCerrarSesion = new javax.swing.JMenuItem();
        itmSalir = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Patitas Felices - Menú principal");
        getContentPane().setLayout(new java.awt.BorderLayout());

        pnlFondo.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 30, 20, 30));
        pnlFondo.setLayout(new java.awt.BorderLayout(15, 15));

        pnlTitulo.setLayout(new java.awt.GridLayout(2, 1, 0, 4));

        lblBienvenida.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblBienvenida.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblBienvenida.setText("Bienvenido(a)");
        pnlTitulo.add(lblBienvenida);

        lblDatos.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblDatos.setText("Rol / Fecha");
        pnlTitulo.add(lblDatos);
        pnlFondo.add(pnlTitulo, java.awt.BorderLayout.NORTH);

        pnlAccesos.setBorder(javax.swing.BorderFactory.createTitledBorder("Accesos rápidos"));
        pnlAccesos.setPreferredSize(new java.awt.Dimension(660, 230));
        pnlAccesos.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER));

        btnEmpleados.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnEmpleados.setPreferredSize(new java.awt.Dimension(190, 60));
        btnEmpleados.setText("Empleados");
        btnEmpleados.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEmpleadosActionPerformed(evt);
            }
        });
        pnlAccesos.add(btnEmpleados);

        btnServicios.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnServicios.setPreferredSize(new java.awt.Dimension(190, 60));
        btnServicios.setText("Servicios");
        btnServicios.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnServiciosActionPerformed(evt);
            }
        });
        pnlAccesos.add(btnServicios);

        btnMedicamentos.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnMedicamentos.setPreferredSize(new java.awt.Dimension(190, 60));
        btnMedicamentos.setText("Medicamentos");
        btnMedicamentos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMedicamentosActionPerformed(evt);
            }
        });
        pnlAccesos.add(btnMedicamentos);

        btnReportes.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnReportes.setPreferredSize(new java.awt.Dimension(190, 60));
        btnReportes.setText("Reportes");
        btnReportes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnReportesActionPerformed(evt);
            }
        });
        pnlAccesos.add(btnReportes);

        btnClientes.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnClientes.setPreferredSize(new java.awt.Dimension(190, 60));
        btnClientes.setText("Clientes");
        btnClientes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClientesActionPerformed(evt);
            }
        });
        pnlAccesos.add(btnClientes);

        btnMascotas.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnMascotas.setPreferredSize(new java.awt.Dimension(190, 60));
        btnMascotas.setText("Mascotas");
        btnMascotas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMascotasActionPerformed(evt);
            }
        });
        pnlAccesos.add(btnMascotas);

        btnCitas.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnCitas.setPreferredSize(new java.awt.Dimension(190, 60));
        btnCitas.setText("Citas");
        btnCitas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCitasActionPerformed(evt);
            }
        });
        pnlAccesos.add(btnCitas);

        btnComprobantes.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnComprobantes.setPreferredSize(new java.awt.Dimension(190, 60));
        btnComprobantes.setText("Comprobantes");
        btnComprobantes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnComprobantesActionPerformed(evt);
            }
        });
        pnlAccesos.add(btnComprobantes);

        btnAtenciones.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnAtenciones.setPreferredSize(new java.awt.Dimension(190, 60));
        btnAtenciones.setText("Atenciones");
        btnAtenciones.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAtencionesActionPerformed(evt);
            }
        });
        pnlAccesos.add(btnAtenciones);
        pnlFondo.add(pnlAccesos, java.awt.BorderLayout.CENTER);

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Clínica Veterinaria Patitas Felices");
        pnlFondo.add(jLabel1, java.awt.BorderLayout.SOUTH);
        getContentPane().add(pnlFondo, java.awt.BorderLayout.CENTER);

        mnuAdministracion.setText("Administración");

        itmEmpleados.setText("Empleados");
        itmEmpleados.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itmEmpleadosActionPerformed(evt);
            }
        });
        mnuAdministracion.add(itmEmpleados);

        itmServicios.setText("Servicios");
        itmServicios.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itmServiciosActionPerformed(evt);
            }
        });
        mnuAdministracion.add(itmServicios);

        itmMedicamentos.setText("Medicamentos");
        itmMedicamentos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itmMedicamentosActionPerformed(evt);
            }
        });
        mnuAdministracion.add(itmMedicamentos);

        itmReportes.setText("Reportes gerenciales");
        itmReportes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itmReportesActionPerformed(evt);
            }
        });
        mnuAdministracion.add(itmReportes);

        barraMenu.add(mnuAdministracion);

        mnuRecepcion.setText("Recepción");

        itmClientes.setText("Clientes");
        itmClientes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itmClientesActionPerformed(evt);
            }
        });
        mnuRecepcion.add(itmClientes);

        itmMascotas.setText("Mascotas");
        itmMascotas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itmMascotasActionPerformed(evt);
            }
        });
        mnuRecepcion.add(itmMascotas);

        itmCitas.setText("Citas");
        itmCitas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itmCitasActionPerformed(evt);
            }
        });
        mnuRecepcion.add(itmCitas);

        itmComprobantes.setText("Comprobantes");
        itmComprobantes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itmComprobantesActionPerformed(evt);
            }
        });
        mnuRecepcion.add(itmComprobantes);

        barraMenu.add(mnuRecepcion);

        mnuVeterinaria.setText("Veterinaria");

        itmAtenciones.setText("Atenciones");
        itmAtenciones.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itmAtencionesActionPerformed(evt);
            }
        });
        mnuVeterinaria.add(itmAtenciones);

        barraMenu.add(mnuVeterinaria);

        mnuSesion.setText("Sesión");

        itmCerrarSesion.setText("Cerrar sesión");
        itmCerrarSesion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itmCerrarSesionActionPerformed(evt);
            }
        });
        mnuSesion.add(itmCerrarSesion);

        itmSalir.setText("Salir");
        itmSalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itmSalirActionPerformed(evt);
            }
        });
        mnuSesion.add(itmSalir);

        barraMenu.add(mnuSesion);

        setJMenuBar(barraMenu);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnEmpleadosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEmpleadosActionPerformed
        abrirEmpleados();
    }//GEN-LAST:event_btnEmpleadosActionPerformed

    private void btnServiciosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnServiciosActionPerformed
        abrirServicios();
    }//GEN-LAST:event_btnServiciosActionPerformed

    private void btnMedicamentosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMedicamentosActionPerformed
        abrirMedicamentos();
    }//GEN-LAST:event_btnMedicamentosActionPerformed

    private void btnReportesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReportesActionPerformed
        abrirReportes();
    }//GEN-LAST:event_btnReportesActionPerformed

    private void btnClientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClientesActionPerformed
        abrirClientes();
    }//GEN-LAST:event_btnClientesActionPerformed

    private void btnMascotasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMascotasActionPerformed
        abrirMascotas();
    }//GEN-LAST:event_btnMascotasActionPerformed

    private void btnCitasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCitasActionPerformed
        abrirCitas();
    }//GEN-LAST:event_btnCitasActionPerformed

    private void btnComprobantesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnComprobantesActionPerformed
        abrirComprobantes();
    }//GEN-LAST:event_btnComprobantesActionPerformed

    private void btnAtencionesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAtencionesActionPerformed
        abrirAtenciones();
    }//GEN-LAST:event_btnAtencionesActionPerformed

    private void itmEmpleadosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itmEmpleadosActionPerformed
        abrirEmpleados();
    }//GEN-LAST:event_itmEmpleadosActionPerformed

    private void itmServiciosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itmServiciosActionPerformed
        abrirServicios();
    }//GEN-LAST:event_itmServiciosActionPerformed

    private void itmMedicamentosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itmMedicamentosActionPerformed
        abrirMedicamentos();
    }//GEN-LAST:event_itmMedicamentosActionPerformed

    private void itmReportesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itmReportesActionPerformed
        abrirReportes();
    }//GEN-LAST:event_itmReportesActionPerformed

    private void itmClientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itmClientesActionPerformed
        abrirClientes();
    }//GEN-LAST:event_itmClientesActionPerformed

    private void itmMascotasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itmMascotasActionPerformed
        abrirMascotas();
    }//GEN-LAST:event_itmMascotasActionPerformed

    private void itmCitasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itmCitasActionPerformed
        abrirCitas();
    }//GEN-LAST:event_itmCitasActionPerformed

    private void itmComprobantesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itmComprobantesActionPerformed
        abrirComprobantes();
    }//GEN-LAST:event_itmComprobantesActionPerformed

    private void itmAtencionesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itmAtencionesActionPerformed
        abrirAtenciones();
    }//GEN-LAST:event_itmAtencionesActionPerformed

    private void itmCerrarSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itmCerrarSesionActionPerformed
        cerrarSesion();
    }//GEN-LAST:event_itmCerrarSesionActionPerformed

    private void itmSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itmSalirActionPerformed
        System.exit(0);
    }//GEN-LAST:event_itmSalirActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuBar barraMenu;
    private javax.swing.JButton btnAtenciones;
    private javax.swing.JButton btnCitas;
    private javax.swing.JButton btnClientes;
    private javax.swing.JButton btnComprobantes;
    private javax.swing.JButton btnEmpleados;
    private javax.swing.JButton btnMascotas;
    private javax.swing.JButton btnMedicamentos;
    private javax.swing.JButton btnReportes;
    private javax.swing.JButton btnServicios;
    private javax.swing.JMenuItem itmAtenciones;
    private javax.swing.JMenuItem itmCerrarSesion;
    private javax.swing.JMenuItem itmCitas;
    private javax.swing.JMenuItem itmClientes;
    private javax.swing.JMenuItem itmComprobantes;
    private javax.swing.JMenuItem itmEmpleados;
    private javax.swing.JMenuItem itmMascotas;
    private javax.swing.JMenuItem itmMedicamentos;
    private javax.swing.JMenuItem itmReportes;
    private javax.swing.JMenuItem itmSalir;
    private javax.swing.JMenuItem itmServicios;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel lblBienvenida;
    private javax.swing.JLabel lblDatos;
    private javax.swing.JMenu mnuAdministracion;
    private javax.swing.JMenu mnuRecepcion;
    private javax.swing.JMenu mnuSesion;
    private javax.swing.JMenu mnuVeterinaria;
    private javax.swing.JPanel pnlAccesos;
    private javax.swing.JPanel pnlFondo;
    private javax.swing.JPanel pnlTitulo;
    // End of variables declaration//GEN-END:variables
}
