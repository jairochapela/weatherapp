package weatherapp;

import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;
import java.util.prefs.Preferences;

import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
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
            try {
                modelo.seleccionarCiudad(ciudadGuardada);
            } catch (IllegalArgumentException e) {
                JOptionPane.showMessageDialog(this, "Ciudad no encontrada: " + ciudadGuardada, "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
            }
        }
        // Especificamos el comportamiento del campo de texto al pulsar Enter
        txtCiudad.addActionListener(evento -> {
            String ciudad = txtCiudad.getText();
            System.out.println("Ciudad seleccionada: " + ciudad);
            prefs.put("ciudad", ciudad);
            actualizar();
        });

        actualizar();
    }


    /**
     * Actualiza la vista con la ciudad seleccionada en las preferencias.
     * Para ello, lee la ciudad de las preferencias, la selecciona en el modelo
     * y actualiza los iconos de predicción (llamando al método actualizarIconos
     * de esta misma clase).
     */
    private void actualizar() {
        Preferences prefs = Preferences.userNodeForPackage(getClass());
        String ciudad = prefs.get("ciudad", null);
        if (ciudad != null) {
            try {
            modelo.seleccionarCiudad(ciudad);
            actualizarIconos();
            } catch (IllegalArgumentException e) {
                JOptionPane.showMessageDialog(this, "Ciudad no encontrada: " + ciudad, "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
            }
        }   
    }

    /**
     * Actualiza los iconos de predicción del panelIconos. Esta acción se realiza
     * en tres pasos:
     * 1. Elimina todos los componentes del panelIconos (si es que hay alguno).
     * 2. Obtiene la fecha actual y, para cada uno de los cinco días obtiene la predicción
     *   correspondiente del modelo.
     * 3. Crea un nuevo IconoDia con el nombre del día de la semana (en formato local) para
     *  cada día de la predicción y lo añade al panelIconos.
     */
    private void actualizarIconos() {
        // Como vamos a renovar esta vista, eliminamos todos los componentes que hubiera.
        panelIconos.removeAll();

        // A partir de la fecha de hoy, obtenemos las predicciones de los cinco días siguientes
        // y las vamos añadiendo como componentes IconoDia en el panelIconos.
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
        // Refrescar el panel para que se vean los nuevos iconos.
        panelIconos.revalidate();
    }


    public static void main(String[] args) {
        Vista vista = new Vista();
        vista.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        vista.setVisible(true);
    }
}