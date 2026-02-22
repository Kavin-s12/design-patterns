package Structural.Adapter.provider;

public class IndWeatherProvider implements WeatherProvider{

    @Override
    public double getTemperature() {
        return 30.0; // Example temperature in Celsius
    }

}
