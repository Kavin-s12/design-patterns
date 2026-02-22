package Structural.Facade.subsystem;

public class SoundSystem {
    public void turnOn() {
        System.out.println("Sound System turned on.");
    }

    public void turnOff() {
        System.out.println("Sound System turned off.");
    }

    public void setVolume(int volume) {
        System.out.println("Sound System volume set to " + volume + ".");
    }

}
