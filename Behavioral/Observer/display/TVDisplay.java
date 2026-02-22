package Behavioral.Observer.display;

public class TVDisplay extends TemperatureDisplay {

    @Override
    public void display() {
        System.out.println("TV Display: Temperature is " + temperature + " C");
    }
}
