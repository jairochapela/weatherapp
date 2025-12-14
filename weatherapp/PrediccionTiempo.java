package weatherapp;

import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.Locale;
import java.util.Map;


public class PrediccionTiempo {
    
    private String ciudad;
    private Map<String, City> catalogoCiudades;
    // private int[] weatherCodes;
    // private double[] temperatures_max;
    // private double[] temperatures_min;
    private Prediccion[] predicciones;

    public PrediccionTiempo() {
        this.ciudad = ""; //Valor nulo, para representar que no se ha seleccionado ciudad.
        // this.weatherCodes = new int[] {0, 0, 0, 0, 0}; // Valores por defecto
        // this.temperatures_max = new double[] {20.0, 20.0, 20.0, 20.0, 20.0};
        // this.temperatures_min = new double[] {10.0, 10.0, 10.0, 10.0, 10.0};

        catalogoCiudades = City.readCities();
    }

    public void seleccionarCiudad(String ciudad) {
        this.ciudad = ciudad;
        City city = catalogoCiudades.get(ciudad);
        if (city != null) {
            downloadDataForCoordinates(city.getLatitude(), city.getLongitude(), city.getTimezone());
        } else {
            System.err.println("Ciudad no encontrada: " + ciudad); 
            throw new IllegalArgumentException("Ciudad no encontrada: " + ciudad);
        }
    }

    public Prediccion obtenerPrediccion(int dayOffset) {
        if (predicciones != null && dayOffset >= 0 && dayOffset < predicciones.length) {
            return predicciones[dayOffset];
        } else {
            return null; // Valor por defecto si la fecha está fuera del rango
        }
    }

    private void downloadDataForCoordinates(double lat, double lon, String timezone) {
        // Lógica para descargar datos meteorológicos de una API externa
        // https://api.open-meteo.com/v1/forecast?latitude=42.33&longitude=-8.54656&daily=weather_code,temperature_2m_max,temperature_2m_min&timezone=Europe%2FBerlin
        String apiUrl = String.format(Locale.US,
            "https://api.open-meteo.com/v1/forecast?latitude=%f&longitude=%f&daily=weather_code,temperature_2m_max,temperature_2m_min&timezone=%s",
            lat, lon, timezone
        );
        predicciones = new Prediccion[5];
        // Código para realizar la solicitud HTTP y procesar la respuesta en JSON
        try {
            String jsonResponse = fetchWeatherData(apiUrl);
            System.out.println("Datos meteorológicos descargados:\n" + jsonResponse);
            // Procesar jsonResponse para extraer datos necesarios
            org.json.JSONObject json = new org.json.JSONObject(jsonResponse);
            for (int i = 0; i < 5; i++) {
                int weatherCode = json.getJSONObject("daily").getJSONArray("weather_code").getInt(i);
                double tempMax = json.getJSONObject("daily").getJSONArray("temperature_2m_max").getDouble(i);
                double tempMin = json.getJSONObject("daily").getJSONArray("temperature_2m_min").getDouble(i);
                predicciones[i] = new Prediccion(weatherCode, tempMax, tempMin);
            }
        } catch (Exception e) {
            System.err.println("Error downloading weather data: " + e.getMessage());
            e.printStackTrace();
        }

    }


    private String fetchWeatherData(String apiUrl) throws Exception {
        java.net.HttpURLConnection connection = (java.net.HttpURLConnection) new java.net.URL(apiUrl).openConnection();
        connection.setRequestMethod("GET");
        connection.setConnectTimeout(5000);
        
        int responseCode = connection.getResponseCode();
        if (responseCode != 200) {
            throw new Exception("API request failed with code " + responseCode + " - " + connection.getResponseMessage());
        }
        
        java.io.BufferedReader reader = new java.io.BufferedReader(
            new java.io.InputStreamReader(connection.getInputStream())
        );
        StringBuilder response = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            response.append(line);
        }
        reader.close();
        
        return response.toString();
    }
}
