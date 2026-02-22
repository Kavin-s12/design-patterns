package Structural.Adapter;

import Structural.Adapter.provider.IndWeatherProvider;
import Structural.Adapter.provider.USWeatherProvider;
import Structural.Adapter.provider.WeatherProvider;

public class Main {
    public static void main(String[] args){
        WeatherProvider indWeather = new IndWeatherProvider();
        WeatherProvider usWeather = new USWeatherAdapter(new USWeatherProvider());

        System.out.println("Weather in India " + indWeather.getTemperature() + " C");
        System.out.println("Weather in USA " + usWeather.getTemperature() + " C");

    }
}
