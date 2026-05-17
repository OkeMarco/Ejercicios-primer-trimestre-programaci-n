package SWING_CONTROLES;

import javax.swing.*;

public class Springboard2 extends JFrame {
    private JPanel panel1;
    private JButton btnCerrar;
    private JLabel lblTexto;

    public Springboard2() {
        setContentPane(panel1);
        setTitle("Ventana nueva frm");
        setSize(300,200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }
}
