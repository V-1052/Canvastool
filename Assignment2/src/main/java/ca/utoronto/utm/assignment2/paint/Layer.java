package ca.utoronto.utm.assignment2.paint;
import java.awt.*;
import java.util.*;
public class Layer {
    private String name;
    ArrayList<ShapeDrawingCommand> commands;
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
    public void undo(){
        commands.remove(commands.size()-1);
    }
    public void execute() {
        for (Command command : commands) {
            command.execute();
        }
    }
    public int getNumofShapes() {
        return commands.size();
    }
}
