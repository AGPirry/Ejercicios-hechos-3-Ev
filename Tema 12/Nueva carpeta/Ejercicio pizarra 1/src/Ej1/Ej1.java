package Ej1;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ej1 extends JFrame {
    private JPanel panel1;
    private JPanel flow1;
    private JButton btnSalir;
    private JCheckBox checkSeleccionar;
    private JButton btnAccion;
    private JRadioButton radioButton1;
    private JRadioButton radioButton2;
    private JRadioButton radioButton3;
    private JComboBox comboBox1;
    private JButton btnVentana;


    public static void main() {
       Ej1 frm = new Ej1();
    }
    public Ej1() {
        setContentPane(panel1);
        setSize(700,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);

        ButtonGroup buttonGroup = new ButtonGroup();

        buttonGroup.add(radioButton1);
        buttonGroup.add(radioButton2);
        buttonGroup.add(radioButton3);

        radioButton1.setActionCommand("Madrid");
        radioButton2.setActionCommand("Barcelona");
        radioButton3.setActionCommand("Valencia");

        //..........................................
        //RADIO BUTTON
        //..........................................

        //..........................................
        //COMBO BOX
        //..........................................

        String [] opciones = {"Madrid", "Barcelona", "Valencia"};

        for ( String opcion : opciones ){
            comboBox1.addItem(opcion);
        }

        //..........................................
        //RADIO BUTTON
        //..........................................

        //..........................................
        //COMBO BOX
        //..........................................
        btnSalir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        btnAccion.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //boolean resultSeleccionar = checkSeleccionar.isSelected();
                //JOptionPane.showMessageDialog(null, "Estado: " + resultSeleccionar, "Estado del Formulario", JOptionPane.INFORMATION_MESSAGE);
            //String resultado = buttonGroup.getSelection().getActionCommand();
            //JOptionPane.showMessageDialog(null,resultado);
                String valor = comboBox1.getSelectedItem().toString();
                int indice = comboBox1.getSelectedIndex();
                JOptionPane.showMessageDialog(null,valor+" "+indice+" "+valor);
            }
        });
        btnVentana.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            Ej1Pt2 objNuevoFormulario = new Ej1Pt2();
            objNuevoFormulario.setVisible(true);
            }
        });
    }

}
