package ca.utoronto.utm.assignment2.paint;

import javafx.scene.input.MouseEvent;

/**
 * BrushDrawingStrategy is a subclass of DrawingStrategy, aiming to handle the mouse events
 * when the user is trying to construct a new instance of brush
 */
public class BrushDrawingStrategy extends DrawingStrategy {

    /**
     * Construct a new BrushDrawingStrategy
     */
    public BrushDrawingStrategy() {
        super();
    }

    /**
     * Start a new object drawn by the brush
     * @param model
     * @param e
     */
    @Override
    public void handleMousePressed(PaintModel model, MouseEvent e) {
        System.out.println("Started Brush");
        Point start = new Point(e.getX(), e.getY());
        Brush brush = new Brush(start);
        brush.setModel(model);
        brush.setThickness(model.getSize());
        brush.setOutline(model.getOutline());
        brush.setColor(model.getColor());
        model.addShape(brush);
    }

    /**
     * Update the object
     * @param model
     * @param e
     */
    @Override
    public void handleMouseDragged(PaintModel model, MouseEvent e) {
        Brush brush = (Brush) model.getLastShape();
        brush.addPoint(new Point(e.getX(), e.getY()));
    }

    /**
     * Finish the object
     * @param model
     * @param e
     */
    @Override
    public void handleMouseReleased(PaintModel model, MouseEvent e) {
        System.out.println("Added Brush");
    }
}
