package weatherapp;

import java.util.Date;

public class PrediccionTiempo {
    
    private String ciudad;

    public PrediccionTiempo() {
        this.ciudad = ""; //Valor nulo, para representar que no se ha seleccionado ciudad.
    }


    public void seleccionarCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String obtenerPrediccion(Date fecha) {
        if (this.ciudad.equals("Berlin")) {
            return "Sunny";
        } else {
            return "Cloudy";
        }
    }

    public double obtenerTemperatura(Date fecha) {
        if (this.ciudad.equals("Berlin")) {
            return 23.1;
        } else {
            return 21.4;
        }
    }

}
