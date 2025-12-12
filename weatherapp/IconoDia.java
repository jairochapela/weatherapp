package weatherapp;

import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class IconoDia extends JPanel{
 
    private JLabel lblDia;
    private JLabel lblIcono;
    private JLabel lblTemperatura;
    
    public IconoDia(String dia, String iconoTiempo, double temperatura) {
       this.lblDia = new JLabel(dia);
       String emoji = "\u2600"; // Ejemplo de emoji para el sol
       switch (iconoTiempo) {
        case "Sunny":
            emoji = "\u2600"; // Sol
            break;
        case "Cloudy":
            emoji = "\u2601"; // Nube
            break;
        case "Rainy":
            emoji = "\u2614"; // Paraguas con lluvia
            break;
        case "Stormy":
            emoji = "\u26A1"; // Rayo
            break;
        case "Snowy":
            emoji = "\u2744"; // Copo de nieve
            break;
        default:
            emoji = "\u2753"; // Signo de interrogación
            break;
       }
       this.lblIcono = new JLabel(emoji);
       this.lblIcono.setFont(getFont().deriveFont(48.0f));

       this.lblTemperatura = new JLabel(String.format("%.1f °C", temperatura));

       setLayout(new BoxLayout(this, BoxLayout.PAGE_AXIS));
       add(lblDia);
       add(lblIcono);
       add(lblTemperatura);
    }
}
