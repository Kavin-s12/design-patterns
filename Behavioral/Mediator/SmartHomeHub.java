package Behavioral.Mediator;

import Behavioral.Mediator.component.Alarm;
import Behavioral.Mediator.component.CoffePot;
import Behavioral.Mediator.component.Component;
import Behavioral.Mediator.component.Sprinkler;

public class SmartHomeHub implements Mediator{
    private Alarm alarm;
    private CoffePot coffePot;
    private Sprinkler sprinkler;

    public void setAlarm(Alarm alarm) {
        this.alarm = alarm;
    }

    public void setCoffePot(CoffePot coffePot) {
        this.coffePot = coffePot;
    }

    public void setSprinkler(Sprinkler sprinkler) {
        this.sprinkler = sprinkler;
    }

    @Override
    public void notify(Component sender, String event) {
        if (sender == alarm) {
            if (event.equals("alarm")) {
                handleAlarmEvent();
            }
        }
    }

    private void handleAlarmEvent() {
        System.out.println("Mediator received alarm event.");
        if (!alarm.isWeekend()) {
            coffePot.startBrewing();
            sprinkler.turnOn();
        } else {
            System.out.println("It's weekend, no need to brew coffee or turn on sprinkler.");
        }
    }

}
