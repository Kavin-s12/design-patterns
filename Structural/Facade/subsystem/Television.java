package Structural.Facade.subsystem;

public class Television {
    public void turnOn() {
        System.out.println("Television turned on.");
    }

    public void turnOff() {
        System.out.println("Television turned off.");
    }

    public void setInput(String input) {
        System.out.println("Television input set to " + input + ".");
    }

}
