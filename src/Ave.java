public class Ave extends Mascota {

    private boolean puedeVolar;

    public Ave(String codigo, String nombre, String raza, String sexo,
            Fecha fechaNac, double peso, Cliente dueno, boolean puedeVolar) {
        super(codigo, nombre, "Ave", raza, sexo, fechaNac, peso, dueno);
        this.puedeVolar = puedeVolar;
    }

    public boolean isPuedeVolar() {
        return puedeVolar;
    }

    public void setPuedeVolar(boolean puedeVolar) {
        this.puedeVolar = puedeVolar;
    }

    /** Las aves tienen un metabolismo muy rápido: se usa 1.5 veces la dosis por kg. */
    @Override
    public double calcularDosis(double mgPorKg) {
        return Math.round(mgPorKg * peso * 1.5 * 100) / 100.0;
    }

    @Override
    public String getNombreCaracteristica() {
        return "Puede volar";
    }

    @Override
    public String getCaracteristica() {
        return puedeVolar ? "Sí" : "No";
    }

    @Override
    public void setCaracteristica(String valor) {
        this.puedeVolar = valor.equals("Sí");
    }

    @Override
    public String getDetalle() {
        return super.getDetalle() + (puedeVolar ? " - vuela" : " - no vuela");
    }
}
