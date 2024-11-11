package ca.utoronto.utm.assignment2.paint;
import java.awt.*;
import java.util.*;

/**
 * Layer provides different sets of shapes, allowing users to modify in a particular set
 */
public class Layer {
    private String name;
    ArrayList<ShapeDrawingCommand> commands;
    ArrayList<ShapeDrawingCommand> undo_commands;
    /**
     * Construct a new layer
     */
    public Layer() {
        commands = new ArrayList<>();undo_commands= new ArrayList<>();
    }

    /**
     * Construct a new layer
     */
    public Layer(String name) {
        this.name = name;
        commands = new ArrayList<>();undo_commands= new ArrayList<>();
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
     *
     * @return the last shape
     */
    public Shape getLastShape(){
        if(commands.size()>0) {return commands.get(commands.size()-1).getShape();
        }

        return null;
    }


    /**
     * Remove the last command and add it to undo_commands
     */
    public void undo() {
        if (commands.size() > 0) {
            ShapeDrawingCommand lastCommand = commands.remove(commands.size() - 1);
            undo_commands.add(lastCommand);
        }
        else {
            System.out.println("Nothing to undo");
        }
    }

    /**
     * Redo the last undone command by moving it back to commands
     */
    public void redo() {
        if (undo_commands.size() > 0) {
            ShapeDrawingCommand lastUndoneCommand = undo_commands.remove(undo_commands.size() - 1);
            commands.add(lastUndoneCommand);
        }
        else {
            System.out.println("Nothing to redo");
        }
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
