/**
 * Clase de apoyo para manejar fechas (dia/mes/anio) sin usar librerias externas.
 * Se usa como tipo de atributo en Mascota, Cita, Medicamento, Comprobante, etc.
 */
public class Fecha {

    private int dia;
    private int mes;
    private int anio;

    public Fecha(int dia, int mes, int anio) {
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
    }

    /**
     * Constructor sobrecargado: recibe un texto con formato dd/mm/aaaa.
     * Si el texto no tiene ese formato, la fecha queda en 0/0/0 y esValida() retorna false.
     */
    public Fecha(String texto) {
        dia = 0;
        mes = 0;
        anio = 0;
        String[] partes = texto.trim().split("/");
        if (partes.length == 3) {
            try {
                dia = Integer.parseInt(partes[0].trim());
                mes = Integer.parseInt(partes[1].trim());
                anio = Integer.parseInt(partes[2].trim());
            } catch (NumberFormatException ex) {
                dia = 0;
                mes = 0;
                anio = 0;
            }
        }
    }

    // ------------------------------------------------ getter - setter
    public int getDia() {
        return dia;
    }

    public void setDia(int dia) {
        this.dia = dia;
    }

    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    // ------------------------------------------------ logica de negocio

    /** Retorna un numero negativo si esta fecha es anterior, 0 si son iguales y positivo si es posterior. */
    public int compararCon(Fecha otra) {
        if (this.anio != otra.anio) {
            return this.anio - otra.anio;
        }
        if (this.mes != otra.mes) {
            return this.mes - otra.mes;
        }
        return this.dia - otra.dia;
    }

    public boolean esAnteriorA(Fecha otra) {
        return compararCon(otra) < 0;
    }

    public boolean esIgualA(Fecha otra) {
        return compararCon(otra) == 0;
    }

    /** Anios completos transcurridos desde esta fecha hasta la fecha recibida (sirve para la edad). */
    public int aniosHasta(Fecha otra) {
        int anios = otra.anio - this.anio;
        if (otra.mes < this.mes || (otra.mes == this.mes && otra.dia < this.dia)) {
            anios--;
        }
        return anios;
    }

    public boolean esValida() {
        if (anio < 1900 || anio > 2100) {
            return false;
        }
        if (mes < 1 || mes > 12) {
            return false;
        }
        return dia >= 1 && dia <= diasDelMes();
    }

    private int diasDelMes() {
        if (mes == 2) {
            if (esBisiesto()) {
                return 29;
            }
            return 28;
        }
        if (mes == 4 || mes == 6 || mes == 9 || mes == 11) {
            return 30;
        }
        return 31;
    }

    private boolean esBisiesto() {
        return (anio % 4 == 0 && anio % 100 != 0) || anio % 400 == 0;
    }

    @Override
    public String toString() {
        return String.format("%02d/%02d/%04d", dia, mes, anio);
    }
}
