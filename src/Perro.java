public class Perro extends Mascota {

    private String tamano;   // Pequeño, Mediano o Grande

    public Perro(String codigo, String nombre, String raza, String sexo,
            Fecha fechaNac, double peso, Cliente dueno, String tamano) {
        super(codigo, nombre, "Perro", raza, sexo, fechaNac, peso, dueno);
        this.tamano = tamano;
    }

    public String getTamano() {
        return tamano;
    }

    public void setTamano(String tamano) {
        this.tamano = tamano;
    }

    /** En perros grandes la dosis por kg se reduce para no sobredosificar. */
    @Override
    public double calcularDosis(double mgPorKg) {
        double factor;
        if (tamano.equals("Grande")) {
            factor = 0.8;
        } else if (tamano.equals("Mediano")) {
            factor = 0.9;
        } else {
            factor = 1.0;
        }
        return Math.round(mgPorKg * peso * factor * 100) / 100.0;
    }

    @Override
    public String getNombreCaracteristica() {
        return "Tamaño";
    }

    @Override
    public String getCaracteristica() {
        return tamano;
    }

    @Override
    public void setCaracteristica(String valor) {
        this.tamano = valor;
    }

    @Override
    public String getDetalle() {
        return super.getDetalle() + " - tamaño " + tamano;
    }
}
