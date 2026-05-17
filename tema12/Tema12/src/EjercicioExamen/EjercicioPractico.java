package EjercicioExamen;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class EjercicioPractico extends JFrame{
    private JPanel panel1;
    private JTextField textField1;
    private JButton btnIncrementar;
    private JButton salirButton;

    public static void main(String[] args) {
        EjercicioPractico frame = new EjercicioPractico();
    }
    public EjercicioPractico() {
        setTitle("Ejercicio Practico");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setContentPane(panel1);
        setSize(400,400);
        setVisible(true);
        setLocationRelativeTo(null);
        textField1.setText("0");

        salirButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        btnIncrementar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               String valor = textField1.getText();
               int num = Integer.parseInt(valor);
              int resultado = num+1;
                textField1.setText(String.valueOf(resultado));
            }
        });
    }
}
