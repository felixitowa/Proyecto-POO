public class Gato extends Mascota {

    private boolean esterilizado;

    public Gato(String codigo, String nombre, String raza, String sexo,
            Fecha fechaNac, double peso, Cliente dueno, boolean esterilizado) {
        super(codigo, nombre, "Gato", raza, sexo, fechaNac, peso, dueno);
        this.esterilizado = esterilizado;
    }

    public boolean isEsterilizado() {
        return esterilizado;
    }

    public void setEsterilizado(boolean esterilizado) {
        this.esterilizado = esterilizado;
    }

    /** Los gatos metabolizan más lento muchos fármacos: se usa el 85% de la dosis. */
    @Override
    public double calcularDosis(double mgPorKg) {
        return Math.round(mgPorKg * peso * 0.85 * 100) / 100.0;
    }

    @Override
    public String getNombreCaracteristica() {
        return "Esterilizado";
    }

    @Override
    public String getCaracteristica() {
        return esterilizado ? "Sí" : "No";
    }

    @Override
    public void setCaracteristica(String valor) {
        this.esterilizado = valor.equals("Sí");
    }

    @Override
    public String getDetalle() {
        return super.getDetalle() + (esterilizado ? " - esterilizado" : " - no esterilizado");
    }
}
