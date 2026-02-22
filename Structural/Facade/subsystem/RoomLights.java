package Structural.Facade.subsystem;

public class RoomLights {
    public void turnOn() {
        System.out.println("Room lights turned on.");
    }

    public void turnOff() {
        System.out.println("Room lights turned off.");
    }

    public void dim(int level) {
        System.out.println("Room lights dimmed to " + level + "%.");
    }
}
