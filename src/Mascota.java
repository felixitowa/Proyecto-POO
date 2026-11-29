/**
 * Mascota asociada a un cliente (RF03). Es abstracta: cada tipo (Perro, Gato, Ave)
 * calcula la dosis sugerida de medicamento de forma distinta.
 */
public abstract class Mascota {

    protected String codigo;
    protected String nombre;
    protected String especie;
    protected String raza;
    protected String sexo;
    protected Fecha fechaNac;
    protected double peso;
    protected String estado;
    protected Cliente dueno;

    public Mascota(String codigo, String nombre, String especie, String raza, String sexo,
            Fecha fechaNac, double peso, Cliente dueno) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.especie = especie;
        this.raza = raza;
        this.sexo = sexo;
        this.fechaNac = fechaNac;
        this.peso = peso;
        this.dueno = dueno;
        this.estado = "Activo";
    }

    // ------------------------------------------------ getter - setter
    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public Fecha getFechaNac() {
        return fechaNac;
    }

    public void setFechaNac(Fecha fechaNac) {
        this.fechaNac = fechaNac;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Cliente getDueno() {
        return dueno;
    }

    public void setDueno(Cliente dueno) {
        this.dueno = dueno;
    }

    // ------------------------------------------------ lógica de negocio
    public int calcularEdad(Fecha hoy) {
        return fechaNac.aniosHasta(hoy);
    }

    /**
     * Dosis sugerida en mg según el peso y la especie.
     * @param mgPorKg dosis de referencia del medicamento (mg por kg de peso)
     */
    public abstract double calcularDosis(double mgPorKg);

    /** Nombre del dato propio de cada tipo: "Tamaño", "Esterilizado" o "Puede volar". */
    public abstract String getNombreCaracteristica();

    /** Valor del dato propio de cada tipo (ej. "Grande" o "Sí"). */
    public abstract String getCaracteristica();

    public abstract void setCaracteristica(String valor);

    public String getDetalle() {
        return codigo + " - " + nombre + " (" + especie + ", " + raza + ", " + peso + " kg)";
    }
}
