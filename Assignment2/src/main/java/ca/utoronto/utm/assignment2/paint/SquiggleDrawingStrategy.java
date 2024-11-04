package ca.utoronto.utm.assignment2.paint;

import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

public class SquiggleDrawingStrategy extends DrawingStrategy{
    public SquiggleDrawingStrategy() {
        super();
    }
    @Override
    public void handleMousePressed(PaintModel model, MouseEvent e, boolean outline) {
        System.out.println("Started Squiggle");
        Point start = new Point(e.getX(), e.getY());
        model.addShape(new Squiggle(start));
    }
    @Override
    public void handleMouseDragged(PaintModel model, MouseEvent e, boolean outline) {
        model.getLastShape().addPoint(new Point(e.getX(), e.getY()));
    }
    @Override
    public void handleMouseReleased(PaintModel model, MouseEvent e, boolean outline) {
        if (model.getLastShape() != null) {
            System.out.println("Added Squiggle");
        }
    }
}
