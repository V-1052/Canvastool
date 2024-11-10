package ca.utoronto.utm.assignment2.paint;
import java.awt.*;
import java.util.*;

/**
 * Layer provides different sets of shapes, allowing users to modify in a particular set
 */
public class Layer {
    private String name;
    ArrayList<ShapeDrawingCommand> commands;

    /**
     * Construct a new layer
     */
    public Layer() {
        commands = new ArrayList<>();
    }

    /**
     * Construct a new layer
     */
    public Layer(String name) {
        this.name = name;
        commands = new ArrayList<>();
    }
    public String getName() {
        return name;
    }
    public void addCommand(ShapeDrawingCommand command) {
        commands.add(command);
    }
    public void removeCommand(Command command) {
        commands.remove(command);
    }
    public Shape getLastShape(){
        if(commands.size()>0) {return commands.get(commands.size()-1).getShape();
        }

        return null;
    }
    public void execute() {
        for (Command command : commands) {
            command.execute();
        }
    }
}
