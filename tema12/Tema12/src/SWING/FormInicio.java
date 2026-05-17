package SWING;

import javax.swing.*;

    class FormInicio extends JFrame {
        public FormInicio () {
            setSize(400, 200);
            setTitle("Hola mundo!");
// Permite cerrar el formulario
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
// Centra la ventana en la pantalla
            setLocationRelativeTo(null);
            setVisible(true);
        }
    }

