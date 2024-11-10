package ca.utoronto.utm.assignment2.paint;

import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

public class SquiggleDrawingStrategy extends DrawingStrategy{
    public SquiggleDrawingStrategy() {
        super();
    }
    @Override
    public void handleMousePressed(PaintModel model, MouseEvent e) {
        System.out.println("Started Squiggle");
        Point start = new Point(e.getX(), e.getY());
        Squiggle squiggle = new Squiggle(start);
        squiggle.setModel(model);
        squiggle.setThickness(model.getSize());
        squiggle.setColor(model.getColor());
        model.addShape(squiggle);
    }
    @Override
    public void handleMouseDragged(PaintModel model, MouseEvent e) {
        model.getLastShape().addPoint(new Point(e.getX(), e.getY()));
    }
    @Override
    public void handleMouseReleased(PaintModel model, MouseEvent e) {
        if (model.getLastShape() != null) {
            System.out.println("Added Squiggle");
        }
    }
}
