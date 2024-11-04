package ca.utoronto.utm.assignment2.paint;

import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

public class OvalDrawingStrategy extends DrawingStrategy {
    public OvalDrawingStrategy() {
        super();
    }

    @Override
    public void handleMousePressed(PaintModel model, MouseEvent e, boolean outline) {
        System.out.println("Started Oval");
        Oval oval = new Oval(new Point(e.getX(), e.getY()), new Point(e.getX(), e.getY()));
        oval.setOutline(outline);
        oval.setColor(model.getColor());
        model.addShape(oval);
    }
    @Override
    public void handleMouseDragged(PaintModel model, MouseEvent e, boolean outline) {
        model.getLastShape().setEnd(new Point(e.getX(), e.getY()));
    }
    @Override
    public void handleMouseReleased(PaintModel model, MouseEvent e, boolean outline) {
        System.out.println("Added Oval");
    }
}
