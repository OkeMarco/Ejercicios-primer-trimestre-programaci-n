package SWINGBORDERLAYOUT;

import javax.swing.*;

public class frmBorderLayout extends JFrame {
    private JPanel panel1;
    private JButton button1;
    private JTextField textField1;

    public static void main(String[] args) {
        SWINGBORDERLAYOUT.frmBorderLayout frmBorderLayout = new SWINGBORDERLAYOUT.frmBorderLayout();
    }

    public frmBorderLayout() {
        setContentPane(panel1);
        setTitle("Formulario de bienvenida");
        setSize(450, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
// Centra la ventana en la pantalla
        setLocationRelativeTo(null);
        setVisible(true);
        
    }
}
