import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Hm extends JFrame {
    private JPanel panel1;
    private JLabel lblMensaje1;
    private JButton btnAcceso1;
    private JButton btnSalir;
    private JLabel lblMensaje2;
    private JButton btnacceso2;
    private JTextField textCajaTexto;
    private JButton btnVentana;


    public static void main() {
        Hm frm = new Hm();
    }

    public Hm() {
        setContentPane(panel1);
        setSize(700,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);

        btnAcceso1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                lblMensaje1.setText("Hola Mundo");
                lblMensaje1.setVisible(true);
                lblMensaje2.setVisible(false);

            }
        });

        btnacceso2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                lblMensaje2.setText("Bienvenido");
                lblMensaje2.setVisible(true);
                lblMensaje1.setVisible(false);
            }
        });

        btnSalir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        btnVentana.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String resultado = textCajaTexto.getText();
                JOptionPane.showMessageDialog(null,resultado);
            }
        });
    }
}
