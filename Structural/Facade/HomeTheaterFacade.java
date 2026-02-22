package Structural.Facade;

import Structural.Facade.subsystem.*;

public class HomeTheaterFacade {
    private Television television;
    private SoundSystem soundSystem;
    private DVDPlayer dvdPlayer;
    private RoomLights roomLights;

    public HomeTheaterFacade(Television television, SoundSystem soundSystem, DVDPlayer dvdPlayer, RoomLights roomLights) {
        this.television = television;
        this.soundSystem = soundSystem;
        this.dvdPlayer = dvdPlayer;
        this.roomLights = roomLights;
    }

    public void watchMovie(String movie) {
        System.out.println("Get ready to watch a movie...");
        roomLights.dim(10);
        television.turnOn();
        television.setInput("DVD");
        soundSystem.turnOn();
        soundSystem.setVolume(20);
        dvdPlayer.turnOn();
        dvdPlayer.play(movie);
    }

    public void endMovie() {
        System.out.println("Shutting down home theater...");
        dvdPlayer.stop();
        dvdPlayer.turnOff();
        soundSystem.turnOff();
        television.turnOff();
        roomLights.turnOn();
    }

    public void listenToMusic() {
        System.out.println("Get ready to listen to music...");
        roomLights.dim(50);
        soundSystem.turnOn();
        soundSystem.setVolume(15);
        // Assuming music can be played directly through the sound system or another component
        System.out.println("Playing some music.");
    }

    public void endMusic() {
        System.out.println("Shutting down music system...");
        soundSystem.turnOff();
        roomLights.turnOn();
    }

}
