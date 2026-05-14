package Ej1;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ej1Pt2 extends JFrame {
    private JPanel panel1;
    private JButton btnCerrar;
    private JLabel lblTexto;

    public Ej1Pt2(){
        setContentPane(panel1);
        setSize(300,200);
        setTitle("Ejercicio Pt2");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);

        btnCerrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
    }
}
