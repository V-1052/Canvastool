package ca.utoronto.utm.assignment2.paint;
import java.awt.*;
import java.util.*;
public class Layer {
    private String name;
    ArrayList<Command> commands;
    public Layer() {
        commands = new ArrayList<>();
    }
    public Layer(String name) {
        this.name = name;
        commands = new ArrayList<>();
    }
    public String getName() {
        return name;
    }
    public void addCommand(Command command) {
        commands.add(command);
    }
    public void removeCommand(Command command) {
        commands.remove(command);
    }
    public void execute() {
        for (Command command : commands) {
            command.execute();
        }
    }
}
