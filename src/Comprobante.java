/**
 * Comprobante de pago generado automáticamente al finalizar una atención (RF08).
 * Es abstracta: Boleta y Factura definen su tipo, serie y datos del cliente.
 *
 * Cálculo: subtotal (servicio + medicamentos) - descuento promocional del servicio
 *          - descuento de cliente frecuente (sobre el servicio) = base; IGV = 18% de la base.
 */
public abstract class Comprobante {

    public static final double IGV = 0.18;
    private static int contador = 0;   // número correlativo

    protected int numero;
    protected Fecha fechaEmision;
    protected AtencionVeterinaria atencion;
    protected DetalleComprobante[] detalles;
    protected int numDet;
    protected double subtotal;
    protected double descPromocional;
    protected double descCliente;
    protected double igv;
    protected double total;

    public Comprobante(AtencionVeterinaria atencion, Fecha fechaEmision) {
        contador++;
        this.numero = contador;
        this.atencion = atencion;
        this.fechaEmision = fechaEmision;
        this.detalles = new DetalleComprobante[25];
        this.numDet = 0;
        generarDetalles();
        calcularTotales();
    }

    // ------------------------------------------------ getter
    public int getNumero() {
        return numero;
    }

    public Fecha getFechaEmision() {
        return fechaEmision;
    }

    public AtencionVeterinaria getAtencion() {
        return atencion;
    }

    public int getNumDet() {
        return numDet;
    }

    public DetalleComprobante getDetalleComprobante(int i) {
        return detalles[i];
    }

    public double getSubtotal() {
        return subtotal;
    }

    public double getDescuento() {
        return Utilitario.redondear(descPromocional + descCliente);
    }

    public double getIgv() {
        return igv;
    }

    public double getTotal() {
        return total;
    }

    // ------------------------------------------------ lógica de negocio
    public void generarDetalles() {
        Servicio s = atencion.getCita().getServicio();
        agregarDetalle(new DetalleComprobante("Servicio: " + s.getNombre(), 1, s.getPrecioBase()));
        for (int i = 0; i < atencion.getNumMed(); i++) {
            DetalleMedicamento d = atencion.getDetalleMedicamento(i);
            agregarDetalle(new DetalleComprobante("Medicamento: " + d.getMedicamento().getNombre(),
                    d.getCantidad(), d.getMedicamento().getPrecioUnitario()));
        }
    }

    private void agregarDetalle(DetalleComprobante d) {
        if (numDet < detalles.length) {
            detalles[numDet] = d;
            numDet++;
        }
    }

    public void calcularTotales() {
        double suma = 0;
        for (int i = 0; i < numDet; i++) {
            suma += detalles[i].calcularImporte();
        }
        Servicio s = atencion.getCita().getServicio();
        subtotal = Utilitario.redondear(suma);
        descPromocional = s.calcularDescuentoPromo();
        // el descuento de cliente frecuente se calcula con polimorfismo (CategoriaCliente)
        descCliente = atencion.getCliente().calcularDescuento(s.getPrecioBase() - descPromocional);
        double base = subtotal - descPromocional - descCliente;
        igv = Utilitario.redondear(base * IGV);
        total = Utilitario.redondear(base + igv);
    }

    public String getNumeroCompleto() {
        String num = String.valueOf(numero);
        while (num.length() < 6) {
            num = "0" + num;
        }
        return getSerie() + "-" + num;
    }

    public abstract String getTipo();

    public abstract String getSerie();

    /** Boleta muestra DNI y nombre; Factura muestra RUC y razón social. */
    public abstract String getDatosCliente();

    /** Boleta retorna el nombre del cliente; Factura, la razón social. */
    public abstract String getNombreCliente();

    public String getDetalle() {
        String texto = "CLÍNICA VETERINARIA \"PATITAS FELICES\"\n";
        texto += getTipo().toUpperCase() + " ELECTRÓNICA  " + getNumeroCompleto() + "\n";
        texto += "Fecha de emisión: " + fechaEmision + "\n";
        texto += getDatosCliente() + "\n";
        texto += "Mascota: " + atencion.getCita().getMascota().getNombre()
                + " (" + atencion.getCita().getMascota().getEspecie() + ")\n";
        texto += "Atendido por: " + atencion.getCita().getVeterinario().getNombreCompleto() + "\n";
        texto += "--------------------------------------------------\n";
        for (int i = 0; i < numDet; i++) {
            DetalleComprobante d = detalles[i];
            texto += d.getCantidad() + " x " + d.getConcepto() + " (" + Utilitario.formatoMoneda(d.getPrecioUnit())
                    + ")  =  " + Utilitario.formatoMoneda(d.calcularImporte()) + "\n";
        }
        texto += "--------------------------------------------------\n";
        texto += "Subtotal:                    " + Utilitario.formatoMoneda(subtotal) + "\n";
        if (descPromocional > 0) {
            texto += "Descuento promocional:     - " + Utilitario.formatoMoneda(descPromocional) + "\n";
        }
        if (descCliente > 0) {
            texto += "Descuento cliente frecuente: - " + Utilitario.formatoMoneda(descCliente) + "\n";
        }
        texto += "IGV (18%):                   " + Utilitario.formatoMoneda(igv) + "\n";
        texto += "TOTAL A PAGAR:               " + Utilitario.formatoMoneda(total) + "\n";
        return texto;
    }
}
