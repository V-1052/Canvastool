package ca.utoronto.utm.assignment2.paint;

import javafx.scene.input.MouseEvent;

/**
 * EraserDrawingStrategy aims to handle mouse events under eraser mode
 */
public class EraserDrawingStrategy extends DrawingStrategy{

    /**
     * Construct a new EraserDrawingStrategy
     */
    public EraserDrawingStrategy() {
        super();
    }

    /**
     * Start to wipe
     * @param model
     * @param e
     */
    @Override
    public void handleMousePressed(PaintModel model, MouseEvent e) {
        System.out.println("Started Eraser");
        Point start = new Point(e.getX(), e.getY());
        Eraser eraser = new Eraser(start);
        eraser.setModel(model);
        eraser.setThickness(model.getSize());
        eraser.setOutline(model.getOutline());
        eraser.setColor(model.getColor());
        model.addShape(eraser);
    }

    /**
     * Keep wiping
     * @param model
     * @param e
     */
    @Override
    public void handleMouseDragged(PaintModel model, MouseEvent e) {
        Eraser eraser = (Eraser) model.getLastShape();
        eraser.addPoint(new Point(e.getX(), e.getY()));
    }

    /**
     * Finish a wipe
     * @param model
     * @param e
     */
    @Override
    public void handleMouseReleased(PaintModel model, MouseEvent e) {
        System.out.println("Added Eraser");
    }
}
