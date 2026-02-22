package Behavioral.Command;

import Behavioral.Command.commands.TurnOffLightCommand;
import Behavioral.Command.commands.TurnOnLightCommand;

public class Main {
    public static void main(String[] args) {
        RemoteControl remote = new RemoteControl();
        Light light = new Light();

        // Turn on the light
        remote.setCommand(new TurnOnLightCommand(light));
        remote.pressButton();

        // Turn off the light
        remote.setCommand(new TurnOffLightCommand(light));
        remote.pressButton();

        // Undo the last command (turn off -> turn on)
        remote.pressUndo();

        // Try to undo again when history is empty or command is null
        remote.pressUndo();
        remote.pressUndo();

        // Set a new command and press
        remote.setCommand(new TurnOnLightCommand(light));
        remote.pressButton();
    }

}
