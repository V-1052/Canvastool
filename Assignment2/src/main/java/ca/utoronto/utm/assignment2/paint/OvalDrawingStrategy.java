package ca.utoronto.utm.assignment2.paint;

import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

/**
 * OvalDrawingStrategy provides methods to deal with mouse events under mode Oval
 */
public class OvalDrawingStrategy extends DrawingStrategy {

    /**
     * Construct a new OvalDrawingStrategy
     */
    public OvalDrawingStrategy() {
        super();
    }

    /**
     * Add a new oval
     * @param model
     * @param e
     */
    @Override
    public void handleMousePressed(PaintModel model, MouseEvent e) {
        System.out.println("Started Oval");
        Oval oval = new Oval(new Point(e.getX(), e.getY()), new Point(e.getX(), e.getY()));
        oval.setModel(model);
        oval.setThickness(model.getSize());
        oval.setOutline(model.getOutline());
        oval.setColor(model.getColor());
        model.addShape(oval);
    }

    /**
     * Update the oval
     * @param model
     * @param e
     */
    @Override
    public void handleMouseDragged(PaintModel model, MouseEvent e) {
        model.getLastShape().setEnd(new Point(e.getX(), e.getY()));
    }

    /**
     * Finish the oval
     * @param model
     * @param e
     */
    @Override
    public void handleMouseReleased(PaintModel model, MouseEvent e) {
        System.out.println("Added Oval");
    }
}
