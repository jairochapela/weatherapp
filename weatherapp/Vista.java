package weatherapp;

import java.util.Date;

import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class Vista extends JFrame {

    private JLabel lblCiudad;
    private JTextField txtCiudad;
    private JPanel panelIconos;
    private static PrediccionTiempo modelo = new PrediccionTiempo();

    public Vista() {
        setTitle("El Tiempo");
        setSize(300, 150);

        lblCiudad = new JLabel("Elija su ciudad:");
        txtCiudad = new JTextField(40);

        JPanel panel = new JPanel();
        add(panel);

        BoxLayout layout = new BoxLayout(panel, BoxLayout.PAGE_AXIS);
        panel.setLayout(layout);

        panel.add(lblCiudad);
        panel.add(txtCiudad);
        txtCiudad.addActionListener(evento -> {
            String ciudad = txtCiudad.getText();
            modelo.seleccionarCiudad(ciudad);
            actualizarIconos();
        });

        panelIconos = new JPanel();
        panel.add(panelIconos);

        actualizarIconos();
    }

    private void actualizarIconos() {
        panelIconos.removeAll();
        Date hoy = new Date(System.currentTimeMillis());
        for (int dia = 0; dia < 5; dia++) {
            Date fecha = new Date(hoy.getTime() + dia * 24 * 60 * 60 * 1000);
            String prediccion = modelo.obtenerPrediccion(fecha);
            double temperatura = modelo.obtenerTemperatura(fecha);  
            panelIconos.add(new IconoDia(fecha.toString(), prediccion, temperatura));
        }
    }


    public static void main(String[] args) {
        Vista vista = new Vista();
        vista.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        vista.setVisible(true);
    }
}