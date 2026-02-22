package Behavioral.Mediator.component;

import Behavioral.Mediator.Mediator;

import java.util.Calendar;

public class Alarm extends Component {
    // Added a manual override for testing purposes
    private boolean isWeekendOverride = false;

    public Alarm(Mediator mediator) {
        super(mediator);
    }

    @Override
    public void operation() {
        doAlarm();
        mediator.notify(this, "alarm");
    }

    public void doAlarm() {
        System.out.println("Alarm is ringing!");
    }

    public boolean isWeekend() {
        if (isWeekendOverride) return true;
        
        Calendar calendar = Calendar.getInstance();
        int day = calendar.get(Calendar.DAY_OF_WEEK);
        return day == Calendar.SATURDAY || day == Calendar.SUNDAY;
    }

    public void setWeekend(boolean isWeekend) {
        this.isWeekendOverride = isWeekend;
    }
}
