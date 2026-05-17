package SWING03;

import SWING02.frmInicio;

import javax.swing.*;

public class Ejercicio3 extends JFrame {
    private JPanel panel2;
    private JLabel prueba;
    private JButton btnAceptar;
    private JTextField cajaTexto;

    public static void main(String[] args){
        Ejercicio3 frame = new Ejercicio3();
    }
    public Ejercicio3() {
        setContentPane(panel2);
        setTitle("Formulario de bienvenida");
        setSize(450,200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
// Centra la ventana en la pantalla
        setLocationRelativeTo(null);
        cajaTexto.setText("Hola mundo");
        setVisible(true);
    }
}

