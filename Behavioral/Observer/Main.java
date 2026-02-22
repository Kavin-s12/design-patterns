package Behavioral.Observer;

import Behavioral.Observer.display.PhoneDisplay;
import Behavioral.Observer.display.TVDisplay;
import Behavioral.Observer.subject.WeatherStation;

public class Main {
    public static void main(String[] args) {
        WeatherStation weatherStation = new WeatherStation();

        PhoneDisplay phoneDisplay = new PhoneDisplay();
        TVDisplay tvDisplay = new TVDisplay();

        System.out.println("--- Registering Observers ---");
        weatherStation.addObserver(phoneDisplay);
        weatherStation.addObserver(tvDisplay);

        System.out.println("\n--- Weather Update: 25 degrees ---");
        weatherStation.setTemperature(25);

        System.out.println("\n--- Removing Phone Display ---");
        weatherStation.removeObserver(phoneDisplay);

        System.out.println("\n--- Weather Update: 30 degrees ---");
        weatherStation.setTemperature(30);
    }
}
