package weatherapp;

public class Prediccion {
    private int weatherCode;
    private double temperatureMax;
    private double temperatureMin;

    public Prediccion(int weatherCode, double temperatureMax, double temperatureMin) {
        this.weatherCode = weatherCode;
        this.temperatureMax = temperatureMax;
        this.temperatureMin = temperatureMin;
    }

    public int getWeatherCode() {
        return weatherCode;
    }

    public double getTemperatureMax() {
        return temperatureMax;
    }

    public double getTemperatureMin() {
        return temperatureMin;
    }

    public String toString() {
        return String.format("Prediccion(weatherCode: %d, temperatureMax: %.1f, temperatureMin: %.1f)",
                weatherCode, temperatureMax, temperatureMin);
    }
}
