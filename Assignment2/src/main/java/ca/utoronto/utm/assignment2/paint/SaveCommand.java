package ca.utoronto.utm.assignment2.paint;

import javafx.scene.paint.Color;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class SaveCommand implements Command {
    private PaintModel model;
    private File file;

    public SaveCommand(PaintModel paintModel, File file) {
        this.model = paintModel;
        this.file = file;
    }

    @Override
    public void execute() {
        try (FileWriter writer = new FileWriter(file)) {
            for (Shape shape : model.getShapes()) {
                writer.write(formatShape(shape) + "\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private String formatShape(Shape shape) {
        Color color = shape.getColor();
        ArrayList<Point> points = shape.getPoints();
        
        StringBuilder sb = new StringBuilder();

        sb.append(shape.getClass().getSimpleName()).append(",")
          .append(color.getRed()).append(",")
          .append(color.getGreen()).append(",")
          .append(color.getBlue());

        for (Point point : points) {
            sb.append(",").append(point.x).append(",").append(point.y);
        }

        if (shape instanceof Circle) {
            Circle circle = (Circle) shape;
            sb.append(",").append(circle.getRadius());
        } else if (shape instanceof Square) {
            Square square = (Square) shape;
            sb.append(",").append(square.getWidth())
              .append(",").append(square.getHeight());
        }
        
        return sb.toString();
    }
}
