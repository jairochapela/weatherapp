package weatherapp;

import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class IconoDia extends JPanel{
 
    private JLabel lblDia;
    private JLabel lblIcono;
    private JLabel lblTemperaturaMax;
    private JLabel lblTemperaturaMin;
    
    public IconoDia(String dia, Prediccion prediccion) {
       this.lblDia = new JLabel(dia);

       String emoji = "\u2753"; // Ejemplo de emoji para "desconocido"
       
       if (prediccion != null) {
        switch (prediccion.getWeatherCode()) {
            case 0:
                emoji = "\u2600"; // Sol
                break;
            case 3:
                emoji = "\u2601"; // Nube
                break;
            case 1:
            case 2:
                emoji = "\u26C5"; // Nube con sol
                break;
            case 45:
            case 48:
                emoji = "\u1F32B"; // Niebla
                break;
            case 51:
            case 53:
            case 55:
            case 56:
            case 57:
            case 61:
            case 63:
            case 65:
            case 66:
            case 67:
            case 80:
            case 81:
            case 82:
                emoji = "\u2614"; // Paraguas con lluvia
                break;
            case 95:
            case 96:
            case 99:
                emoji = "\u26A1"; // Rayo
                break;
            case 71:
            case 73:
            case 75:
            case 77:
            case 85:
            case 86:
                emoji = "\u2744"; // Copo de nieve
                break;
            default:
                emoji = "\u2753"; // Signo de interrogación
                break;
        }
       }
       this.lblIcono = new JLabel(emoji);
       this.lblIcono.setFont(getFont().deriveFont(48.0f));

       this.lblTemperaturaMax = new JLabel(
        prediccion==null? "N/A" : String.format("%.1f °C", prediccion.getTemperatureMax()));
       this.lblTemperaturaMin = new JLabel(
        prediccion==null? "N/A" : String.format("%.1f °C", prediccion.getTemperatureMin()));   

       setLayout(new BoxLayout(this, BoxLayout.PAGE_AXIS));
       add(lblDia);
       add(lblIcono);
       add(lblTemperaturaMax);
       add(lblTemperaturaMin);
    }
}
