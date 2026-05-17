package EjercicioExamen;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ConvertidorColor extends JFrame {
    private JPanel panel1;
    private JLabel lblTitulo;
    private JButton btnInput;
    private JButton btnConvertir;
    private JButton btnSalir;
    private JRadioButton rbtnRojo;
    private JRadioButton rbtnAzul;
    private JRadioButton rbtn3;
    private JPanel JpanelColor;

    public static void main(String[] args){
        ConvertidorColor covertidor = new ConvertidorColor();
    }
    public ConvertidorColor() {
        setContentPane(panel1);
        setTitle("Formulario de bienvenida");
        setSize(450,200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
// Centra la ventana en la pantalla
        setLocationRelativeTo(null);
        setVisible(true);



        btnSalir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        btnConvertir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(rbtnRojo.isSelected()){
                    JpanelColor.setBackground(Color.RED);
                }
                if(rbtnAzul.isSelected()){
                    JpanelColor.setBackground(Color.BLUE);
                }
                if(rbtn3.isSelected()){
                   JpanelColor.setBackground(Color.GREEN);
                }
            }
        });
    }
}
