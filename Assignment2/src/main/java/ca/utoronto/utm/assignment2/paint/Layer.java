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

    /**
     * get the name of the layer
     * @return
     */
    public String getName() {
        return name;
    }

    /**
     * add a new command to this.commands
     * @param command
     */
    public void addCommand(ShapeDrawingCommand command) {
        commands.add(command);
    }

    /**
     * remove the command in this.commands
     * @param command
     */
    public void removeCommand(Command command) {
        commands.remove(command);
    }

    /**
     *
     * @return the last shape
     */
    public Shape getLastShape(){
        if(commands.size()>0) {return commands.get(commands.size()-1).getShape();
        }

        return null;
    }

    /**
     * Remove the last command
     */
    public void undo(){
        commands.remove(commands.size()-1);
    }


    /**
     * execute the commands
     */
    public void execute() {
        for (Command command : commands) {
            command.execute();
        }
    }
    public int getNumofShapes() {
        return commands.size();
    }
}
