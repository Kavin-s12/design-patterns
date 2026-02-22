package Structural.Adapter;

import Structural.Adapter.provider.USWeatherProvider;
import Structural.Adapter.provider.WeatherProvider;

public class USWeatherAdapter implements WeatherProvider {
    private final USWeatherProvider usWeatherProvider;

    public USWeatherAdapter(USWeatherProvider usWeatherProvider) {
        this.usWeatherProvider = usWeatherProvider;
    }

    public double covertToDegree(double temp){
        return (temp - 32) * 5 / 9;
    }

    @Override
    public double getTemperature() {
        return Math.round(covertToDegree(usWeatherProvider.getTemperatureInFahrenheit()) * 10) / 10.0;
    }
}
