package Structural.Facade.subsystem;

public class DVDPlayer {
    public void turnOn() {
        System.out.println("DVD Player turned on.");
    }

    public void turnOff() {
        System.out.println("DVD Player turned off.");
    }

    public void play(String movie) {
        System.out.println("Playing movie: " + movie);
    }

    public void stop() {
        System.out.println("DVD Player stopped.");
    }

    public void pause() {
        System.out.println("DVD Player paused.");
    }
}
