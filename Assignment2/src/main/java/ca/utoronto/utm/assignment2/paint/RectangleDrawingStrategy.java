package ca.utoronto.utm.assignment2.paint;

import javafx.event.EventType;

import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

/**
 * RectangleDrawingStrategy aims to handle mouse events under rectangle mode
 */
public class RectangleDrawingStrategy extends DrawingStrategy{

    /**
     * constructs a new RectangleDrawingStrategy
     */
    public RectangleDrawingStrategy() {
        super();
    }

    /**
     * add a new rectangle
     * @param model
     * @param e
     */
    @Override
    public void handleMousePressed(PaintModel model, MouseEvent e) {
        System.out.println("Started Rectangle");
        Point start = new Point(e.getX(), e.getY());
        Rectangle rect = new Rectangle(start);
        rect.setModel(model);
        rect.setThickness(model.getSize());
        rect.setOutline(model.getOutline());
        rect.setColor(model.getColor());
        model.addShape(rect);
    }

    /**
     * update the rectangle
     * @param model
     * @param e
     */
    @Override
    public void handleMouseDragged(PaintModel model, MouseEvent e) {
        model.getLastShape().setEnd(new Point(e.getX(), e.getY()));
    }

    /**
     * finish the rectangle
     * @param model
     * @param e
     */
    @Override
    public void handleMouseReleased(PaintModel model, MouseEvent e) {
        System.out.println("Added Rectangle");
    }

}
