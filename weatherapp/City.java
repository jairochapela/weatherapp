package weatherapp;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

public class City {
    private String name;
    private double latitude;
    private double longitude;
    private String timezone;

    public City(String name, double latitude, double longitude, String timezone) {
        this.name = name;
        this.latitude = latitude;
        this.longitude = longitude;
        this.timezone = timezone;
    }

    public String getName() {
        return name;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public String getTimezone() {
        return timezone;
    }

    
    /**
     * Este método lee los datos de las ciudades de un archivo CSV y devuelve un mapa
     * que asocia el nombre de la ciudad con su objeto City correspondiente.
     * @return Mapa de ciudades.
     */
    public static Map<String, City> readCities() {
        Map<String, City> cities = new HashMap<>();
        // Lógica para leer el archivo y poblar el mapa de ciudades
        // Por ejemplo, podríamos leer un archivo CSV con columnas: name,latitude,longitude,timezone
        InputStream stream = City.class.getResourceAsStream("/cities.csv");
        try (BufferedReader br = new BufferedReader(new InputStreamReader(stream))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    String name = parts[0];
                    double latitude = Double.parseDouble(parts[1]);
                    double longitude = Double.parseDouble(parts[2]);
                    String timezone = parts[3];
                    City city = new City(name, latitude, longitude, timezone);
                    cities.put(name, city);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return cities;
    }
}