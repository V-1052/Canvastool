package ca.utoronto.utm.assignment2.paint;

import javafx.event.EventType;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;

/**
 * PolylineDrawingStrategy provides a drawing method under mode Polyline
 */
public class PolylineDrawingStrategy extends DrawingStrategy {
    private boolean newline = true;

    /**
     * Constructs a new PolylineDrawingStrategy
     */
    public PolylineDrawingStrategy() {
        super();
    }

    /**
     * useless method, just for formating
     * @param model
     * @param e
     */
    @Override
    public void handleMousePressed(PaintModel model, MouseEvent e) {}

    /**
     * useless method, just for formating
     * @param model
     * @param e
     */
    @Override
    public void handleMouseDragged(PaintModel model, MouseEvent e) {}

    /**
     * useless method, just for formating
     * @param model
     * @param e
     */
    @Override
    public void handleMouseReleased(PaintModel model, MouseEvent e) {}

    /**
     * handle every click event
     * @param model
     * @param e
     */
    public void handleMouseClicked(PaintModel model, MouseEvent e) {
        if (model.getLastShape() == null||!model.getLastShape().getType().equals("Polyline")) {
            newline = true;
        }

        if (e.getButton() == MouseButton.SECONDARY && !newline) {
            Shape polyline = model.getLastShape();
            polyline.removePoint();
            newline = true;
            System.out.println("Added Polyline");
        }
        else if (e.getButton() == MouseButton.PRIMARY && newline) {
            System.out.println("Started Polyline (right click to stop)");
            newline = false;
            Polyline polyline = new Polyline(new Point(e.getX(), e.getY()));
            polyline.setModel(model);
            polyline.setThickness(model.getSize());
            polyline.setColor(model.getColor());
            polyline.addPoint(new Point(e.getX(), e.getY()));
            System.out.println(polyline.getPoints().size());
            model.addShape(polyline);
        }
        else if (e.getButton() == MouseButton.PRIMARY){
            Shape polyline = model.getLastShape();
            polyline.addPoint(new Point(e.getX(), e.getY()));
        }
    }

    /**
     * Set a preview of the polyline
     * @param model
     * @param e
     */
    public void handleMouseMoved(PaintModel model, MouseEvent e) {
        if (!newline) {
            Polyline p = (Polyline) model.getLastShape();
            p.removePoint();
            p.addPoint(new Point(e.getX(), e.getY()));
        }
    }

    /**
     * Allocate the handle method based on the event type
     * @param model
     * @param e
     */
    @Override
    public void handle(PaintModel model, MouseEvent e) {
        EventType<MouseEvent> mouseEventType = (EventType<MouseEvent>) e.getEventType();
        if (mouseEventType == MouseEvent.MOUSE_PRESSED) {
            handleMousePressed(model, e);
        } else if (mouseEventType == MouseEvent.MOUSE_DRAGGED) {
            handleMouseDragged(model, e);
        } else if (mouseEventType == MouseEvent.MOUSE_RELEASED) {
            handleMouseReleased(model, e);
        } else if (mouseEventType == MouseEvent.MOUSE_CLICKED) {
            handleMouseClicked(model, e);
        } else if (mouseEventType == MouseEvent.MOUSE_MOVED) {
            handleMouseMoved(model, e);
        }
    }
}
