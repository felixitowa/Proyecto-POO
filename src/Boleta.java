public class Boleta extends Comprobante {

    private String dniCliente;
    private String nombreCliente;

    public Boleta(AtencionVeterinaria atencion, Fecha fechaEmision) {
        super(atencion, fechaEmision);
        Cliente c = atencion.getCliente();
        this.dniCliente = c.getDni();
        this.nombreCliente = c.getNombreCompleto();
    }

    public String getDniCliente() {
        return dniCliente;
    }

    @Override
    public String getNombreCliente() {
        return nombreCliente;
    }

    @Override
    public String getTipo() {
        return "Boleta";
    }

    @Override
    public String getSerie() {
        return "B001";
    }

    @Override
    public String getDatosCliente() {
        return "Cliente: " + nombreCliente + "   DNI: " + dniCliente;
    }
}
