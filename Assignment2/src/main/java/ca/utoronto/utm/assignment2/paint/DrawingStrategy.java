package ca.utoronto.utm.assignment2.paint;

import javafx.event.EventType;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

public abstract class DrawingStrategy {

    abstract void handleMousePressed(PaintModel model, MouseEvent e, boolean outline);
    abstract void handleMouseDragged(PaintModel model, MouseEvent e, boolean outline);
    abstract void handleMouseReleased(PaintModel model, MouseEvent e, boolean outline);
    public void handle(PaintModel model, MouseEvent e, boolean outline) {

        EventType<MouseEvent> mouseEventType = (EventType<MouseEvent>) e.getEventType();
        if (mouseEventType == MouseEvent.MOUSE_PRESSED) {
            handleMousePressed(model, e, outline);
        } else if (mouseEventType == MouseEvent.MOUSE_DRAGGED) {
            handleMouseDragged(model, e, outline);
        } else if (mouseEventType == MouseEvent.MOUSE_RELEASED) {
            handleMouseReleased(model, e, outline);
        }
    }
}
