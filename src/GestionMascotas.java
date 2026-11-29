/**
 * Administra el arreglo de objetos Mascota (RF03). Puede guardar Perro, Gato y Ave
 * en el mismo arreglo porque todos son Mascota (polimorfismo).
 */
public class GestionMascotas {

    private Mascota[] mascotas;
    private int numMas;
    private int secuencia;   // para generar códigos M001, M002...

    public GestionMascotas() {
        mascotas = new Mascota[200];
        numMas = 0;
        secuencia = 0;
    }

    // ------------------------------------------------ getter
    public int getNumMas() {
        return numMas;
    }

    public Mascota getMascota(int i) {
        return mascotas[i];
    }

    // ------------------------------------------------ lógica de negocio
    public String generarCodigo() {
        secuencia++;
        return String.format("M%03d", secuencia);
    }

    /** Código que tendrá la próxima mascota (sin avanzar la secuencia). */
    public String verSiguienteCodigo() {
        return String.format("M%03d", secuencia + 1);
    }

    public boolean agregar(Mascota m) {
        if (numMas == mascotas.length || buscarPorCodigo(m.getCodigo()) != -1) {
            return false;
        }
        mascotas[numMas] = m;
        numMas++;
        return true;
    }

    /** Retorna la posición de la mascota con ese código o -1 si no existe. */
    public int buscarPorCodigo(String codigo) {
        for (int i = 0; i < numMas; i++) {
            if (mascotas[i].getCodigo().equalsIgnoreCase(codigo)) {
                return i;
            }
        }
        return -1;
    }

    /** Modifica la mascota existente (mismo código). El tipo de mascota no cambia. */
    public boolean modificar(Mascota datos) {
        int p = buscarPorCodigo(datos.getCodigo());
        if (p == -1) {
            return false;
        }
        Mascota m = mascotas[p];
        m.setNombre(datos.getNombre());
        m.setRaza(datos.getRaza());
        m.setSexo(datos.getSexo());
        m.setFechaNac(datos.getFechaNac());
        m.setPeso(datos.getPeso());
        m.setEstado(datos.getEstado());
        m.setDueno(datos.getDueno());
        m.setCaracteristica(datos.getCaracteristica());   // cada tipo actualiza su propio dato
        return true;
    }

    public boolean eliminar(String codigo) {
        int p = buscarPorCodigo(codigo);
        if (p == -1) {
            return false;
        }
        for (int i = p; i < numMas - 1; i++) {
            mascotas[i] = mascotas[i + 1];
        }
        numMas--;
        return true;
    }

    /** Cantidad de mascotas registradas a nombre de un cliente. */
    public int contarPorCliente(String dni) {
        int cantidad = 0;
        for (int i = 0; i < numMas; i++) {
            if (mascotas[i].getDueno().getDni().equals(dni)) {
                cantidad++;
            }
        }
        return cantidad;
    }
}
