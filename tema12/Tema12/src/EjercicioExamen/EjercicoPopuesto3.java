package EjercicioExamen;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class EjercicoPopuesto3 extends JFrame {
    private JPanel panel1;
    private JButton nuevaVentanaButton;

    public static void main(String [] args){
        EjercicoPopuesto3 ejercico = new EjercicoPopuesto3();
    }
    public EjercicoPopuesto3() {
        setTitle("Ejercicio Examen");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400,400);
        setVisible(true);
        setContentPane(panel1);
        setLocationRelativeTo(null);





        nuevaVentanaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null,"Nueva ventana");
            }
        });
    }
}
