package SWING_CONTROLES;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Springboard extends JFrame {
    private JPanel panel1;
    private JCheckBox chkSeleccionar;
    private JButton btnSalir;
    private JButton btnAccion;
    private JPanel holi;
    private JRadioButton madridRadioButton;
    private JRadioButton barcelonaRadioButton;
    private JRadioButton valenciaRadioButton;
    private JPanel Combo;
    private JComboBox cmbCapitales;
    private JButton btnVentana;

    public static void main(String[] args) {
        Springboard frame = new Springboard();
    }
    public Springboard() {

            setContentPane(panel1);
            setTitle("Ventana nueva frm");
            setSize(300,200);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
// Centra la ventana en la pantalla
            setLocationRelativeTo(null);


// Radio Button
        ButtonGroup buttonGroup = new ButtonGroup();
        buttonGroup.add(madridRadioButton);
        buttonGroup.add(barcelonaRadioButton);
        buttonGroup.add(valenciaRadioButton);

        madridRadioButton.setActionCommand("Madrid");
        barcelonaRadioButton.setActionCommand("Barcelona");
        valenciaRadioButton.setActionCommand("Valencia");
// Radio Button

// Combo box
        String [] array = {"Madrid","Barcelona","Valencia"};
        for(String s : array){
            cmbCapitales.addItem(s);
// Combo box
        }

        setVisible(true);
        btnSalir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        btnAccion.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
// Accion checkBox
//                boolean resultchkSeleccionar = chkSeleccionar.isSelected();
//                JOptionPane.showMessageDialog(null, "Estado: "+resultchkSeleccionar, "Estado del formulario: ", JOptionPane.INFORMATION_MESSAGE);

// Accion buttons
//                String resultRadioButton= buttonGroup.getSelection().getActionCommand();
//                JOptionPane.showMessageDialog(null,resultRadioButton);

// Accion comboBox
                  String valor = cmbCapitales.getSelectedItem().toString();
                  int indice= cmbCapitales.getSelectedIndex();

                  JOptionPane.showMessageDialog(null," - " + valor);
            }
        });
        btnVentana.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
             Springboard2 obj = new Springboard2();
             obj.setVisible(true);
            }
        });
    }
}
