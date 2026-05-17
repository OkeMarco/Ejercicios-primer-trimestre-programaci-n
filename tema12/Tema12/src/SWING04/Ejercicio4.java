package SWING04;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ejercicio4 extends JFrame {
    private JPanel panel4;
    private JPanel Arriba;
    private JPanel Abajo;
    private JButton button1;
    private JButton button2;
    private JTextField textField1;
    private JTextField textField2;


    public static void main(String[] args){
            SWING04.Ejercicio4 frame = new SWING04.Ejercicio4();
        }
        public Ejercicio4() {
            setContentPane(panel4);
            setTitle("Formulario de bienvenida");
            setSize(450,200);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
// Centra la ventana en la pantalla
            setLocationRelativeTo(null);
            setVisible(true);
            button2.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    
                }
            });
        }
    }


