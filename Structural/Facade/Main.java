package Structural.Facade;

import Structural.Facade.subsystem.*;

public class Main {
    public static void main(String[] args) {
        // Create subsystem components
        Television television = new Television();
        SoundSystem soundSystem = new SoundSystem();
        DVDPlayer dvdPlayer = new DVDPlayer();
        RoomLights roomLights = new RoomLights();

        // Create the Facade
        HomeTheaterFacade homeTheater = new HomeTheaterFacade(television, soundSystem, dvdPlayer, roomLights);

        // Use the Facade to watch a movie
        System.out.println("--- Watching a Movie ---");
        homeTheater.watchMovie("The Matrix");
        System.out.println("\n--- Ending the Movie ---");
        homeTheater.endMovie();

        System.out.println("\n--- Listening to Music ---");
        homeTheater.listenToMusic();
        System.out.println("\n--- Ending Music ---");
        homeTheater.endMusic();
    }

}
