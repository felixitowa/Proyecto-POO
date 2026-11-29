import javax.swing.UIManager;

/**
 * Clase principal: crea la clinica, carga los datos de prueba y abre el login.
 */
public class Principal {

    public static void main(String[] args) {
        configurarTextos();
        Clinica clinica = new Clinica("Patitas Felices");
        clinica.cargarDatosIniciales();
        FrmLogin login = new FrmLogin(clinica);
        login.setVisible(true);
    }

    /** Textos en español para los mensajes de JOptionPane (Aceptar, Sí, No, Mensaje). */
    public static void configurarTextos() {
        UIManager.put("OptionPane.okButtonText", "Aceptar");
        UIManager.put("OptionPane.yesButtonText", "Sí");
        UIManager.put("OptionPane.noButtonText", "No");
        UIManager.put("OptionPane.cancelButtonText", "Cancelar");
        UIManager.put("OptionPane.messageDialogTitle", "Mensaje");
        UIManager.put("OptionPane.titleText", "Seleccione una opción");
    }
}
