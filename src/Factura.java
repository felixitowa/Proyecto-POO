/**
 * Factura: obliga a registrar RUC y razón social (RF08).
 */
public class Factura extends Comprobante {

    private String ruc;
    private String razonSocial;

    public Factura(AtencionVeterinaria atencion, Fecha fechaEmision, String ruc, String razonSocial) {
        super(atencion, fechaEmision);
        this.ruc = ruc;
        this.razonSocial = razonSocial;
    }

    public String getRuc() {
        return ruc;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    /** RUC peruano: 11 dígitos que empiezan con 10 o 20. */
    public static boolean esRucValido(String ruc) {
        String r = ruc.trim();
        return r.length() == 11 && Utilitario.esSoloDigitos(r) && (r.startsWith("10") || r.startsWith("20"));
    }

    @Override
    public String getTipo() {
        return "Factura";
    }

    @Override
    public String getSerie() {
        return "F001";
    }

    @Override
    public String getNombreCliente() {
        return razonSocial;
    }

    @Override
    public String getDatosCliente() {
        return "Razón social: " + razonSocial + "   RUC: " + ruc;
    }
}
