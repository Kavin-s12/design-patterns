package Behavioral.Command;

import Behavioral.Command.commands.Command;

import java.util.ArrayDeque;
import java.util.Deque;

public class RemoteControl {
    private Command command;
    private final Deque<Command> history = new ArrayDeque<>();

    public void setCommand(Command command) {
        this.command = command;
    }

    public void pressButton() {
        if (command == null) {
            System.out.println("No command set.");
            return;
        }
        command.execute();
        history.push(command);
    }

    public void pressUndo() {
        if (history.isEmpty()) {
            System.out.println("Nothing to undo.");
            return;
        }

        Command lastCommand = history.pop();
        lastCommand.undo();
    }
}
