package FORMULARIOS;

import MODELO.Usuario;
import REPOSITORIO.UsuarioDAO;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class frmUsuarioAcceso  extends JFrame{
    private JPanel panel1;
    private JButton btnAlta;
    private JButton btnEntrar;
    private JButton btnSalir;
    private JLabel lblAcceso;
    private JTextField txtUsuario;
    private JTextField txtPassword;
    private JLabel lblUsuario;
    private JLabel lblPassword;

    public static void main(String[] args) {
        frmUsuarioAcceso frm = new frmUsuarioAcceso();
    }
    public frmUsuarioAcceso() {
        setContentPane(panel1);
        setSize(600,200);
        setTitle("Usuario Acceso");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
        setLocationRelativeTo(null);
        btnSalir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        btnEntrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String usuario = txtUsuario.getText();
                String password = txtPassword.getText();
//                JOptionPane.showMessageDialog(null, "Usuario" + usuario, "Password" + password, JOptionPane.INFORMATION_MESSAGE);
                UsuarioDAO objUsuarioDAO = new UsuarioDAO();
                boolean resultado= objUsuarioDAO.esUsuarioCorrecto(usuario,password);
                JOptionPane.showMessageDialog(null,resultado);
            }
        });
        btnAlta.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

            }
        });
        btnAlta.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frmUsuarioAlta alta = new frmUsuarioAlta();
                alta.setVisible(true);
                frmUsuarioAcceso.this.dispose();
            }
        });
    }
}
