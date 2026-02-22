package Behavioral.Mediator;

import Behavioral.Mediator.component.Alarm;
import Behavioral.Mediator.component.CoffePot;
import Behavioral.Mediator.component.Sprinkler;

public class Main {
    public static void main(String[] args) {
        SmartHomeHub hub = new SmartHomeHub();

        Alarm alarm = new Alarm(hub);
        CoffePot coffePot = new CoffePot(hub);
        Sprinkler sprinkler = new Sprinkler(hub);

        hub.setAlarm(alarm);
        hub.setCoffePot(coffePot);
        hub.setSprinkler(sprinkler);

        System.out.println("--- Scenario 1: Weekday ---");
        alarm.setWeekend(false); // Force weekday
        alarm.operation();

        System.out.println("\n--- Scenario 2: Weekend ---");
        alarm.setWeekend(true); // Force weekend
        alarm.operation();
    }
}
