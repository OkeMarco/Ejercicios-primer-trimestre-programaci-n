package SWING02;

import javax.swing.*;

public class frmInicio extends JFrame {

    private JPanel Jpanel;
    private JLabel lblTexto;
    public static void main(String[] args){
        frmInicio frame = new frmInicio();
    }
    public frmInicio() {
        setContentPane(Jpanel);
        setTitle("Formulario de bienvenida");
        setSize(450,200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
// Centra la ventana en la pantalla
        setLocationRelativeTo(null);
        lblTexto.setText("Hola mundo");
        setVisible(true);
    }
}
