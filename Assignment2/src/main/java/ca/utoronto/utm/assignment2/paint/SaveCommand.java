package ca.utoronto.utm.assignment2.paint;

import javafx.scene.paint.Color;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

/**
 * The SaveCommand class is responsible for saving the current shapes in the PaintModel to a file.
 */
public class SaveCommand implements Command {
    private PaintModel model;
    private File file;

    /**
     * Creates a SaveCommand with the specified PaintModel and file.
     *
     * @param paintModel The PaintModel containing shapes to save.
     * @param file       The file to save the shapes to.
     */

    public SaveCommand(PaintModel paintModel, File file) {
        this.model = paintModel;
        this.file = file;
    }

    /**
     * Executes the SaveCommand by writing the shapes from the PaintModel to the specified file.
     */

    @Override
    public void execute() {
        try (FileWriter writer = new FileWriter(file)) {
            for (Layer layer : model.getLayers()) {
                for (ShapeDrawingCommand command : layer.commands) {
                    Shape shape = command.getShape();
                    writer.write(formatShape(shape) + "\n");
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    /**
     * Formats a Shape object into a string representation suitable for saving to a file.
     *
     * @param shape The Shape object.
     * @return A string representation of the Shape.
     */

    private String formatShape(Shape shape) {
        Color color = shape.getColor();
        ArrayList<Point> points = shape.getPoints();
        
        StringBuilder sb = new StringBuilder();

        sb.append(shape.getClass().getSimpleName()).append(",")
          .append(color.getRed()).append(",")
          .append(color.getGreen()).append(",")
          .append(color.getBlue()).append(",")
          .append(shape.getThickness()).append(",")
                .append(shape.getOutline());

        for (Point point : points) {
            sb.append(",").append(point.x).append(",").append(point.y);
        }

        if (shape.getType().equals("Circle")) {
            Circle circle = (Circle) shape;
            sb.append(",").append(circle.getRadius());
        } else if (shape.getType().equals("Square")) {
            Square square = (Square) shape;
            sb.append(",").append(square.getWidth())
              .append(",").append(square.getHeight());
        } else if (shape.getType().equals("Rectangle")) {
            Rectangle rectangle = (Rectangle) shape;
            sb.append(",").append(rectangle.GetWidth())
                    .append(",").append(rectangle.GetHeight());
        }
        return sb.toString();
    }
}
