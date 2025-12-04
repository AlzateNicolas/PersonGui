import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Ejecutar la interfaz en el hilo de eventos de Swing
        // Esto es importante para que la interfaz funcione correctamente
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                // Crear la ventana
                VentanaRegistro ventana = new VentanaRegistro();

                // Hacer visible la ventana
                ventana.setVisible(true);
            }
        });
    }
}