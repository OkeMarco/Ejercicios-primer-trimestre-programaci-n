package FORMULARIOS;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class frmUsuarioAlta extends JFrame{
    private JPanel panel1;
    private JButton btnGuardar;
    private JButton btnCerrar;
    private JLabel lblAcceso;
    private JTextField textField1;
    private JTextField textField2;
    private JLabel lblUsuario;
    private JLabel lblPassword;

    public static void main(String[] args) {
        frmUsuarioAlta frm = new frmUsuarioAlta();
    }
    public frmUsuarioAlta() {
        setContentPane(panel1);
        setSize(600,200);
        setTitle("Usuario Acceso");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
        setLocationRelativeTo(null);



        btnCerrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frmUsuarioAcceso login = new frmUsuarioAcceso();
                login.setVisible(true);
                dispose();
            }
        });
    }
}
