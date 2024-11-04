package ca.utoronto.utm.assignment2.paint;

import javafx.event.EventType;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

public abstract class DrawingStrategy {
    private Color drawingColor = Color.BLACK;
    abstract void handleMousePressed(PaintModel model, MouseEvent e);
    abstract void handleMouseDragged(PaintModel model, MouseEvent e);
    abstract void handleMouseReleased(PaintModel model, MouseEvent e);
    public void setDrawingColor(Color drawingColor){
        this.drawingColor=drawingColor;
    }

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
