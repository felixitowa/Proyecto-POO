/**
 * Clase de apoyo para manejar horas (hora:minuto) sin usar librerias externas.
 * Se usa en Cita (hora de inicio y fin) y en CambioEstado.
 */
public class Hora {

    private int hora;
    private int minuto;

    public Hora(int hora, int minuto) {
        this.hora = hora;
        this.minuto = minuto;
    }

    /**
     * Constructor sobrecargado: recibe un texto con formato hh:mm.
     * Si el texto no tiene ese formato, la hora queda en -1:-1 y esValida() retorna false.
     */
    public Hora(String texto) {
        hora = -1;
        minuto = -1;
        String[] partes = texto.trim().split(":");
        if (partes.length == 2) {
            try {
                hora = Integer.parseInt(partes[0].trim());
                minuto = Integer.parseInt(partes[1].trim());
            } catch (NumberFormatException ex) {
                hora = -1;
                minuto = -1;
            }
        }
    }

    // ------------------------------------------------ getter - setter
    public int getHora() {
        return hora;
    }

    public void setHora(int hora) {
        this.hora = hora;
    }

    public int getMinuto() {
        return minuto;
    }

    public void setMinuto(int minuto) {
        this.minuto = minuto;
    }

    // ------------------------------------------------ logica de negocio

    /** Cantidad de minutos desde las 00:00 (facilita comparar y sumar horas). */
    public int aMinutos() {
        return hora * 60 + minuto;
    }

    public Hora sumarMinutos(int minutos) {
        int total = aMinutos() + minutos;
        return new Hora(total / 60, total % 60);
    }

    public boolean esAnteriorA(Hora otra) {
        return this.aMinutos() < otra.aMinutos();
    }

    public boolean esValida() {
        return hora >= 0 && hora <= 23 && minuto >= 0 && minuto <= 59;
    }

    @Override
    public String toString() {
        return String.format("%02d:%02d", hora, minuto);
    }
}
