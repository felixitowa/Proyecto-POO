/**
 * Clase central del sistema: contiene (composicion) a todos los gestores
 * con sus arreglos de objetos y guarda al usuario que inicio sesion.
 */
public class Clinica {

    private String nombre;
    private GestionEmpleados gEmpleados;
    private GestionServicios gServicios;
    private GestionClientes gClientes;
    private GestionMascotas gMascotas;
    private GestionCitas gCitas;
    private GestionAtenciones gAtenciones;
    private GestionMedicamentos gMedicamentos;
    private GestionComprobantes gComprobantes;
    private Empleado usuarioActual;
    private Fecha fechaHoy;

    public Clinica(String nombre) {
        this.nombre = nombre;
        gEmpleados = new GestionEmpleados();
        gServicios = new GestionServicios();
        gClientes = new GestionClientes();
        gMascotas = new GestionMascotas();
        gCitas = new GestionCitas();
        gAtenciones = new GestionAtenciones();
        gMedicamentos = new GestionMedicamentos();
        gComprobantes = new GestionComprobantes();
        fechaHoy = new Fecha(1, 12, 2026);
    }

    // ------------------------------------------------ getter - setter
    public String getNombre() {
        return nombre;
    }

    public GestionEmpleados getGEmpleados() {
        return gEmpleados;
    }

    public GestionServicios getGServicios() {
        return gServicios;
    }

    public GestionClientes getGClientes() {
        return gClientes;
    }

    public GestionMascotas getGMascotas() {
        return gMascotas;
    }

    public GestionCitas getGCitas() {
        return gCitas;
    }

    public GestionAtenciones getGAtenciones() {
        return gAtenciones;
    }

    public GestionMedicamentos getGMedicamentos() {
        return gMedicamentos;
    }

    public GestionComprobantes getGComprobantes() {
        return gComprobantes;
    }

    public Empleado getUsuarioActual() {
        return usuarioActual;
    }

    public Fecha getFechaHoy() {
        return fechaHoy;
    }

    public void setFechaHoy(Fecha fechaHoy) {
        this.fechaHoy = fechaHoy;
    }

    // ------------------------------------------------ lógica de negocio
    public boolean iniciarSesion(String usuario, String contrasena) {
        int p = gEmpleados.autenticar(usuario, contrasena);
        if (p == -1) {
            return false;
        }
        usuarioActual = gEmpleados.getEmpleado(p);
        return true;
    }

    /**
     * RF06 + RF07 + RF08 + RF09: finaliza la atención, genera automáticamente
     * la boleta o factura y suma la atención al historial del cliente.
     * @return "OK" o el motivo por el que no se pudo finalizar.
     */
    public String finalizarAtencion(AtencionVeterinaria a, String tipo, String ruc, String razonSocial) {
        boolean esFactura = tipo.equals("Factura");
        if (esFactura && !Factura.esRucValido(ruc)) {
            return "Para emitir factura ingrese un RUC válido (11 dígitos, empieza con 10 o 20).";
        }
        if (esFactura && Utilitario.estaVacio(razonSocial)) {
            return "Para emitir factura la razón social es obligatoria.";
        }
        if (gComprobantes.getNumComp() == gComprobantes.getCapacidad()) {
            return "No hay espacio para más comprobantes.";
        }
        if (!a.finalizar()) {
            return "Solo se puede finalizar una atención en curso que tenga diagnóstico.";
        }
        if (esFactura) {
            gComprobantes.generarFactura(a, fechaHoy, ruc, razonSocial);
        } else {
            gComprobantes.generarBoleta(a, fechaHoy);
        }
        // se registra después de facturar: el descuento de cliente frecuente
        // se aplica desde la siguiente atención (RF09)
        a.getCliente().registrarAtencionFinalizada();
        return "OK";
    }

    /** Datos de prueba para poder usar el sistema desde el inicio (todo en memoria). */
    public void cargarDatosIniciales() {
        // ---- empleados
        gEmpleados.agregar(new Administrador("70000001", "Rosa", "Quispe López", "admin", "admin123"));
        gEmpleados.agregar(new Recepcionista("70000002", "Carlos", "Ramos Díaz", "recep", "recep123"));
        Veterinario vet1 = new Veterinario("70000003", "Ana", "Torres Vega", "vet", "vet123", "Medicina general");
        Veterinario vet2 = new Veterinario("70000004", "Luis", "Mendoza Ríos", "vet2", "vet123", "Cirugía");
        gEmpleados.agregarVeterinario(vet1);
        gEmpleados.agregarVeterinario(vet2);

        // ---- servicios
        Servicio consulta = new Servicio("S001", "Consulta médica", 50, 30);
        Servicio vacuna = new Servicio("S002", "Vacunación", 40, 20, 10);
        Servicio banio = new Servicio("S003", "Baño", 35, 45);
        Servicio peluqueria = new Servicio("S004", "Peluquería", 45, 60);
        Servicio hospital = new Servicio("S005", "Hospitalización", 120, 240);
        Servicio cirugia = new Servicio("S006", "Cirugía menor", 250, 120);
        gServicios.agregar(consulta);
        gServicios.agregar(vacuna);
        gServicios.agregar(banio);
        gServicios.agregar(peluqueria);
        gServicios.agregar(hospital);
        gServicios.agregar(cirugia);

        // ---- clientes
        Cliente maria = new Cliente("45678912", "María", "Fernández Soto", "987654321",
                "maria.fernandez@gmail.com", "Av. Javier Prado 1234, San Isidro");
        Cliente jorge = new Cliente("41234567", "Jorge", "Paredes Luna", "912345678",
                "jorge.paredes@hotmail.com", "Jr. Las Flores 456, Surco");
        Cliente lucia = new Cliente("47896541", "Lucía", "Campos Rojas", "998877665",
                "lucia.campos@gmail.com", "Calle Los Olivos 789, La Molina");
        gClientes.agregar(maria);
        gClientes.agregar(jorge);
        gClientes.agregar(lucia);

        // ---- mascotas (una de cada tipo)
        Mascota firulais = new Perro(gMascotas.generarCodigo(), "Firulais", "Labrador", "Macho",
                new Fecha(15, 3, 2021), 28.5, maria, "Grande");
        gMascotas.agregar(firulais);
        Mascota michi = new Gato(gMascotas.generarCodigo(), "Michi", "Siamés", "Hembra",
                new Fecha(2, 8, 2022), 4.2, maria, true);
        gMascotas.agregar(michi);
        Mascota piolin = new Ave(gMascotas.generarCodigo(), "Piolín", "Canario", "Macho",
                new Fecha(10, 1, 2024), 0.03, jorge, true);
        gMascotas.agregar(piolin);
        Mascota rocky = new Perro(gMascotas.generarCodigo(), "Rocky", "Shih Tzu", "Macho",
                new Fecha(20, 6, 2019), 6.8, lucia, "Pequeño");
        gMascotas.agregar(rocky);

        // ---- medicamentos (uno vencido para probar la validación)
        Medicamento amoxi = new Medicamento("MED01", "Amoxicilina 250 mg", 100, 2.50, new Fecha(31, 12, 2027), 10);
        Medicamento melox = new Medicamento("MED02", "Meloxicam 1.5 mg", 40, 3.00, new Fecha(30, 6, 2027), 0.1);
        Medicamento iver = new Medicamento("MED03", "Ivermectina 1%", 30, 1.80, new Fecha(15, 10, 2026), 0.2);
        Medicamento metro = new Medicamento("MED04", "Metronidazol 500 mg", 60, 1.50, new Fecha(31, 3, 2028), 15);
        gMedicamentos.agregar(amoxi);
        gMedicamentos.agregar(melox);
        gMedicamentos.agregar(iver);
        gMedicamentos.agregar(metro);

        // ---- historial: atenciones finalizadas en noviembre (María queda como cliente frecuente)
        Fecha fechaReal = fechaHoy;
        registrarHistorial(firulais, vet1, consulta, new Fecha(3, 11, 2026), new Hora(9, 0),
                "Otitis externa leve", amoxi, 6, "Boleta");
        registrarHistorial(michi, vet1, vacuna, new Fecha(10, 11, 2026), new Hora(10, 0),
                "Vacuna triple felina aplicada", "Boleta");
        registrarHistorial(firulais, vet2, banio, new Fecha(12, 11, 2026), new Hora(11, 0),
                "Baño medicado por dermatitis", "Factura");
        registrarHistorial(piolin, vet1, consulta, new Fecha(17, 11, 2026), new Hora(15, 30),
                "Control general, buen estado", "Boleta");
        registrarHistorial(michi, vet2, peluqueria, new Fecha(20, 11, 2026), new Hora(16, 0),
                "Corte higiénico", "Boleta");
        registrarHistorial(rocky, vet2, cirugia, new Fecha(24, 11, 2026), new Hora(9, 0),
                "Extracción de masa cutánea benigna", melox, 4, "Boleta");
        registrarHistorial(firulais, vet1, vacuna, new Fecha(26, 11, 2026), new Hora(17, 0),
                "Vacuna antirrábica anual", "Boleta");
        fechaHoy = fechaReal;

        // ---- citas programadas para hoy
        gCitas.registrar(new Cita(firulais, vet1, consulta, fechaHoy, new Hora(9, 0)), fechaHoy);
        gCitas.registrar(new Cita(rocky, vet1, banio, fechaHoy, new Hora(10, 0)), fechaHoy);
        gCitas.registrar(new Cita(piolin, vet2, consulta, fechaHoy, new Hora(11, 0)), fechaHoy);
    }

    /** Registra una atención ya finalizada (sin medicamentos) para el historial de ejemplo. */
    private void registrarHistorial(Mascota m, Veterinario v, Servicio s, Fecha f, Hora h,
            String diagnostico, String tipoComprobante) {
        fechaHoy = f;
        Cita c = new Cita(m, v, s, f, h);
        if (gCitas.registrar(c, fechaHoy).equals("OK") && gAtenciones.iniciarAtencion(c)) {
            AtencionVeterinaria a = gAtenciones.getAtencion(gAtenciones.buscarPorCita(c));
            a.registrarDiagnostico(diagnostico, "Paciente estable", "Control en 15 días");
            finalizarAtencion(a, tipoComprobante, "20123456789", "Inversiones Fernández SAC");
        }
    }

    /** Sobrecarga: registra una atención finalizada con un medicamento suministrado. */
    private void registrarHistorial(Mascota m, Veterinario v, Servicio s, Fecha f, Hora h,
            String diagnostico, Medicamento med, int cantidad, String tipoComprobante) {
        fechaHoy = f;
        Cita c = new Cita(m, v, s, f, h);
        if (gCitas.registrar(c, fechaHoy).equals("OK") && gAtenciones.iniciarAtencion(c)) {
            AtencionVeterinaria a = gAtenciones.getAtencion(gAtenciones.buscarPorCita(c));
            a.registrarDiagnostico(diagnostico, "Paciente estable", "Control en 15 días");
            a.agregarMedicamento(med, cantidad, fechaHoy);
            finalizarAtencion(a, tipoComprobante, "20123456789", "Inversiones Fernández SAC");
        }
    }
}
