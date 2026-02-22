package Behavioral.Observer.display;

public class PhoneDisplay extends TemperatureDisplay {

    @Override
    public void display() {
        System.out.println("Phone Display: Temperature is " + temperature + " C");
    }
}
