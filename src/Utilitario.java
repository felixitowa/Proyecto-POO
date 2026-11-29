/**
 * Metodos de apoyo (static) para validar los datos de los formularios
 * y dar formato a los montos. Lo usan las tres partes del sistema.
 */
public class Utilitario {

    public static boolean estaVacio(String texto) {
        return texto.trim().isEmpty();
    }

    public static boolean esSoloDigitos(String texto) {
        if (estaVacio(texto)) {
            return false;
        }
        for (int i = 0; i < texto.length(); i++) {
            if (!Character.isDigit(texto.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /** DNI peruano: exactamente 8 digitos. */
    public static boolean esDni(String texto) {
        return texto.trim().length() == 8 && esSoloDigitos(texto.trim());
    }

    /** Celular: 9 digitos y empieza con 9. */
    public static boolean esTelefono(String texto) {
        return texto.trim().length() == 9 && esSoloDigitos(texto.trim())
                && texto.trim().charAt(0) == '9';
    }

    /** Validacion sencilla de correo: texto@dominio.ext sin espacios. */
    public static boolean esCorreo(String texto) {
        texto = texto.trim();
        if (estaVacio(texto) || texto.contains(" ")) {
            return false;
        }
        int arroba = texto.indexOf('@');
        int punto = texto.lastIndexOf('.');
        return arroba > 0 && arroba == texto.lastIndexOf('@') && punto > arroba + 1
                && punto < texto.length() - 1;
    }

    public static boolean esEntero(String texto) {
        try {
            Integer.parseInt(texto.trim());
            return true;
        } catch (NumberFormatException ex) {
            return false;
        }
    }

    public static boolean esDecimal(String texto) {
        try {
            Double.parseDouble(texto.trim());
            return true;
        } catch (NumberFormatException ex) {
            return false;
        }
    }

    /** Redondea a 2 decimales. */
    public static double redondear(double valor) {
        return Math.round(valor * 100) / 100.0;
    }

    /** Ejemplo: 12.5 -> "S/ 12.50" */
    public static String formatoMoneda(double valor) {
        long centimos = Math.round(valor * 100);
        long soles = centimos / 100;
        long resto = Math.abs(centimos % 100);
        return "S/ " + soles + "." + (resto < 10 ? "0" : "") + resto;
    }
}
