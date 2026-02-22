package Behavioral.Observer.display;

public abstract class TemperatureDisplay implements Observer {
    protected float temperature;
    
    @Override
    public void update(float temperature) {
        this.temperature = temperature;
        display();
    }

    public abstract void display();
}
