package EjercicioExamen;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ConversionMonedas extends JFrame {
    private JPanel panel1;
    private JLabel lblTitulo;
    private JButton btnObtener;
    private JButton btnSalir;
    private JTextField textField1;
    private JLabel lblImporte;
    private JRadioButton rbtnEuros;
    private JRadioButton rbtnPesos;
    private JComboBox comboBox1;
    private JLabel lblTotal;

    public static void main(String[] args) {
ConversionMonedas moneda = new ConversionMonedas();

}
    public ConversionMonedas() {

        setContentPane(panel1);
        setTitle("Formulario de bienvenida");
        setSize(450,200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
// Centra la ventana en la pantalla
        setLocationRelativeTo(null);
        setVisible(true);

        String [] monedas= {"Yen", "Peso", "Dolar"};

        for(String moneda: monedas) {
            comboBox1.addItem(moneda);
        }


        btnSalir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        btnObtener.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String comboMoneda = comboBox1.getSelectedItem().toString();
//                String moneda = textField1.getText();
                int cantidad= Integer.parseInt(textField1.getText());
                switch (comboMoneda) {
                    case "Yen":
                        cantidad=cantidad*3;
                        lblTotal.setText("Cantidad de monedas: "+cantidad);
                        break;
                    case "Peso":
                        cantidad=cantidad*5;
                        lblTotal.setText("Cantidad de monedas: "+cantidad);
                        break;
                    case "Dolar":
                        cantidad=cantidad*2;
                        lblTotal.setText("Cantidad de monedas: "+cantidad);
                        break;
                }
            }
        });
    }
}
