package ca.utoronto.utm.assignment2.paint;

import javafx.scene.paint.Color;
import java.io.File;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class OpenCommand implements Command {
    private PaintModel model;
    private File file;

    public OpenCommand(PaintModel paintModel, File file) {
        this.model = paintModel;
        this.file = file;
    }

    @Override
    public void execute() {
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            model.getShapes().clear();
            
            String line;
            while ((line = reader.readLine()) != null) {
                Shape shape = createShape(line);
                if (shape != null) {
                    model.addShape(shape);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private Shape createShape(String line) {
        String[] parts = line.split(",");
        String shapeType = parts[0];

        Color color = Color.color(
            Double.parseDouble(parts[1]),
            Double.parseDouble(parts[2]),
            Double.parseDouble(parts[3])
        );

        Shape shape = null;
        
        switch (shapeType) {
            case "Circle":
                Point center = new Point(
                    Double.parseDouble(parts[4]),
                    Double.parseDouble(parts[5])
                );
                double radius = Double.parseDouble(parts[6]);
                shape = new Circle(center, (int)radius);
                break;
                
            case "Square":
                Point start = new Point(
                    Double.parseDouble(parts[4]),
                    Double.parseDouble(parts[5])
                );
                shape = new Square(start);
                Point end = new Point(
                    Double.parseDouble(parts[6]),
                    Double.parseDouble(parts[7])
                );
                ((Square)shape).setEnd(end);
                break;
                
            case "Curve":
            case "Polyline":
            case "Squiggle":
            case "Triangle":

                Point firstPoint = new Point(
                    Double.parseDouble(parts[4]),
                    Double.parseDouble(parts[5])
                );
                
                switch (shapeType) {
                    case "Curve": shape = new Curve(firstPoint); break;
                    case "Polyline": shape = new Polyline(firstPoint); break;
                    case "Squiggle": shape = new Squiggle(firstPoint); break;
                    case "Triangle": shape = new Triangle(firstPoint); break;
                }
                
                // 添加其余的点
                for (int i = 6; i < parts.length; i += 2) {
                    Point point = new Point(
                        Double.parseDouble(parts[i]),
                        Double.parseDouble(parts[i + 1])
                    );
                    shape.addPoint(point);
                }
                break;
                
            case "Oval":
                Point ovalStart = new Point(
                    Double.parseDouble(parts[4]),
                    Double.parseDouble(parts[5])
                );
                Point ovalEnd = new Point(
                    Double.parseDouble(parts[6]),
                    Double.parseDouble(parts[7])
                );
                shape = new Oval(ovalStart, ovalEnd);
                break;
        }
        
        if (shape != null) {
            shape.setColor(color);
        }
        
        return shape;
    }
} 