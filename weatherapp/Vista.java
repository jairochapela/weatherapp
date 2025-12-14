package weatherapp;

import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;
import java.util.prefs.Preferences;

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
        setSize(400, 250);

        lblCiudad = new JLabel("Elija su ciudad:");
        txtCiudad = new JTextField(40);
        

        JPanel panel = new JPanel();
        add(panel);

        BoxLayout layout = new BoxLayout(panel, BoxLayout.PAGE_AXIS);
        panel.setLayout(layout);

        panel.add(lblCiudad);
        panel.add(txtCiudad);

        panelIconos = new JPanel();
        panel.add(panelIconos);

        // Preferencias para guardar la ciudad seleccionada
        Preferences prefs = Preferences.userNodeForPackage(getClass());
        String ciudadGuardada = prefs.get("ciudad", null);
        if (ciudadGuardada != null) {
            txtCiudad.setText(ciudadGuardada);
            modelo.seleccionarCiudad(ciudadGuardada);
        }
        txtCiudad.addActionListener(evento -> {
            String ciudad = txtCiudad.getText();
            System.out.println("Ciudad seleccionada: " + ciudad);
            prefs.put("ciudad", ciudad);
            actualizar();
        });

        actualizar();
    }


    private void actualizar() {
        Preferences prefs = Preferences.userNodeForPackage(getClass());
        String ciudad = prefs.get("ciudad", null);
        if (ciudad != null) {
            modelo.seleccionarCiudad(ciudad);
            actualizarIconos();
        }   
    }

    private void actualizarIconos() {
        panelIconos.removeAll();
        Date hoy = new Date(System.currentTimeMillis());
        for (int dia = 0; dia < 5; dia++) {
            Prediccion prediccion = modelo.obtenerPrediccion(dia);
            Calendar cal = Calendar.getInstance();
            cal.setTime(hoy);
            cal.add(Calendar.DAY_OF_YEAR, dia);
            Date fecha = cal.getTime();
            System.out.println("Prediccion para " + fecha + ": " + prediccion);
            // Patrón de fecha: día de la semana en formato local
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE");
            panelIconos.add(new IconoDia(
                formatter.format(fecha.toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDate()),
                prediccion));
        }
        panelIconos.revalidate();
    }


    public static void main(String[] args) {
        Vista vista = new Vista();
        vista.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        vista.setVisible(true);
    }
}