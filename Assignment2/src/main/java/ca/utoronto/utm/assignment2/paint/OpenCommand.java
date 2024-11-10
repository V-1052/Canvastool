package ca.utoronto.utm.assignment2.paint;

import javafx.scene.paint.Color;
import java.io.File;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 * The OpenCommand class is responsible for loading saved shapes from a file and adding them to the PaintModel.
 */

public class OpenCommand implements Command {
    private PaintModel model;
    private File file;

    /**
     * Creates an OpenCommand with the specified PaintModel and file.
     *
     * @param paintModel The PaintModel to add loaded shapes to.
     * @param file       The file to load shapes from.
     */
    public OpenCommand(PaintModel paintModel, File file) {
        this.model = paintModel;
        this.file = file;
    }
    /**
     * Executes the OpenCommand by reading shapes from the provided file and adding them to the PaintModel.
     */
    @Override
    public void execute() {
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            model.getLayers().clear();
            Layer layer = new Layer("Imported Layer");
            model.addLayer(layer);

            String line = reader.readLine();
            while (line != null) {
                Shape shape = createShape(line);
                if (shape != null) {
                    layer.addCommand(new ShapeDrawingCommand(shape));
                }
                line = reader.readLine();
            }
            model.update();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    /**
     * Creates a Shape object based on the provided line of text from the file.
     *
     * @param line The line containing shape information.
     * @return The created Shape object, or null if the line cannot be parsed into a valid shape.
     */

    private Shape createShape(String line) {
        String[] parts = line.split(",");
        if (parts.length < 5) return null;

        String shapeType = parts[0];
        Color color = Color.color(
                Double.parseDouble(parts[1]),
                Double.parseDouble(parts[2]),
                Double.parseDouble(parts[3])
        );
        int thickness = Integer.parseInt(parts[4]);
        boolean filled = Boolean.parseBoolean(parts[5]);
        Shape shape = null;

        switch (shapeType) {
            case "Circle":
                    Point center = new Point(
                            Double.parseDouble(parts[6]),
                            Double.parseDouble(parts[7])
                    );
                    double radius = Double.parseDouble(parts[8]);
                    shape = new Circle(center, (int)radius);
                break;

            case "Square":
                    Point start = new Point(
                            Double.parseDouble(parts[6]),
                            Double.parseDouble(parts[7])
                    );
                    shape = new Square(start);
                    Point end = new Point(
                            Double.parseDouble(parts[8]),
                            Double.parseDouble(parts[9])
                    );
                    ((Square)shape).setEnd(end);
                break;

            case "Curve":
                if (parts.length >= 10) {
                    Point firstPoint = new Point(
                            Double.parseDouble(parts[6]),
                            Double.parseDouble(parts[7])
                    );
                    shape = new Curve(firstPoint);

                    Point secondPoint = new Point(
                            Double.parseDouble(parts[8]),
                            Double.parseDouble(parts[9])
                    );
                    shape.addPoint(secondPoint);

                    Point thirdPoint = new Point(
                            Double.parseDouble(parts[10]),
                            Double.parseDouble(parts[11])
                    );
                    shape.addPoint(thirdPoint);
                }
                break;
            case "Polyline":
                if (parts.length >= 8) {
                    Point firstPoint = new Point(
                            Double.parseDouble(parts[6]),
                            Double.parseDouble(parts[7])
                    );
                    shape = new Polyline(firstPoint);

                    for (int i = 8; i + 1 < parts.length; i += 2) {
                        Point point = new Point(
                                Double.parseDouble(parts[i]),
                                Double.parseDouble(parts[i + 1])
                        );
                        shape.addPoint(point);
                    }
                }
                break;

            case "Squiggle":
                if (parts.length >= 8) {
                    Point firstPoint = new Point(
                            Double.parseDouble(parts[6]),
                            Double.parseDouble(parts[7])
                    );
                    shape = new Squiggle(firstPoint);

                    for (int i = 8; i + 1 < parts.length; i += 2) {
                        Point point = new Point(
                                Double.parseDouble(parts[i]),
                                Double.parseDouble(parts[i + 1])
                        );
                        shape.addPoint(point);
                    }
                }
                break;

            case "Triangle":
                if (parts.length >= 8) {
                    Point triangleFirstPoint = new Point(
                            Double.parseDouble(parts[6]),
                            Double.parseDouble(parts[7])
                    );
                    shape = new Triangle(triangleFirstPoint);
                    for (int i = 8; i + 1 < parts.length; i += 2) {
                        Point point = new Point(
                                Double.parseDouble(parts[i]),
                                Double.parseDouble(parts[i + 1])
                        );
                        shape.addPoint(point);
                    }
                }
                break;

            case "Rectangle":
                Point rectStart = new Point(
                        Double.parseDouble(parts[6]),
                        Double.parseDouble(parts[7])
                );
                Point rectEnd = new Point(
                        Double.parseDouble(parts[8]),
                        Double.parseDouble(parts[9])
                );
                shape = new Rectangle(rectStart);
                ((Rectangle)shape).setEnd(rectEnd);
                break;

            case "Brush":
                if (parts.length >= 8) {
                    Point firstPoint = new Point(
                            Double.parseDouble(parts[6]),
                            Double.parseDouble(parts[7])
                    );
                    shape = new Brush(firstPoint);

                    for (int i = 8; i + 1 < parts.length; i += 2) {
                        Point point = new Point(
                                Double.parseDouble(parts[i]),
                                Double.parseDouble(parts[i + 1])
                        );
                        shape.addPoint(point);
                    }
                }
                break;

            case "Eraser":
                if (parts.length >= 8) {
                    Point firstPoint = new Point(
                            Double.parseDouble(parts[6]),
                            Double.parseDouble(parts[7])
                    );
                    shape = new Eraser(firstPoint);

                    for (int i = 8; i + 1 < parts.length; i += 2) {
                        Point point = new Point(
                                Double.parseDouble(parts[i]),
                                Double.parseDouble(parts[i + 1])
                        );
                        shape.addPoint(point);
                    }
                }
                break;
        }

        if (shape != null) {
            shape.setColor(color);
            shape.setThickness(thickness);
            shape.setModel(model);
            shape.setOutline(filled);
        }

        return shape;
    }
}