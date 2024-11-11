package ca.utoronto.utm.assignment2.paint;

import javafx.event.EventType;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

/**
 * DrawingStrategy provides methods to handle the mouse events
 */
public abstract class DrawingStrategy {

    abstract void handleMousePressed(PaintModel model, MouseEvent e);
    abstract void handleMouseDragged(PaintModel model, MouseEvent e);
    abstract void handleMouseReleased(PaintModel model, MouseEvent e);

    /**
     * Allocate the correct handle to the mouseevent
     * @param model
     * @param e
     */
    public void handle(PaintModel model, MouseEvent e) {

        EventType<MouseEvent> mouseEventType = (EventType<MouseEvent>) e.getEventType();
        if (mouseEventType == MouseEvent.MOUSE_PRESSED) {
            handleMousePressed(model, e);
        } else if (mouseEventType == MouseEvent.MOUSE_DRAGGED) {
            handleMouseDragged(model, e);
        } else if (mouseEventType == MouseEvent.MOUSE_RELEASED) {
            handleMouseReleased(model, e);
        }
    }
}
