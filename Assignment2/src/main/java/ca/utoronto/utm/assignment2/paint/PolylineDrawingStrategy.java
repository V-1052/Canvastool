package ca.utoronto.utm.assignment2.paint;

import javafx.event.EventType;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;

public class PolylineDrawingStrategy extends DrawingStrategy {
    private boolean newline = true;

    public PolylineDrawingStrategy() {
        super();
    }
    @Override
    public void handleMousePressed(PaintModel model, MouseEvent e, boolean outline) {}
    @Override
    public void handleMouseDragged(PaintModel model, MouseEvent e, boolean outline) {}
    @Override
    public void handleMouseReleased(PaintModel model, MouseEvent e, boolean outline) {}

    public void handleMouseClicked(PaintModel model, MouseEvent e, boolean outline) {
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
            polyline.addPoint(new Point(e.getX(), e.getY()));
            model.addShape(polyline);
        }
        else if (e.getButton() == MouseButton.PRIMARY){
            Shape polyline = model.getLastShape();
            polyline.addPoint(new Point(e.getX(), e.getY()));
        }
    }

    public void handleMouseMoved(PaintModel model, MouseEvent e, boolean outline) {
        if (!newline) {
            Polyline p = (Polyline) model.getLastShape();
            p.removePoint();
            p.addPoint(new Point(e.getX(), e.getY()));
        }
    }
    @Override
    public void handle(PaintModel model, MouseEvent e, boolean outline) {
        EventType<MouseEvent> mouseEventType = (EventType<MouseEvent>) e.getEventType();
        if (mouseEventType == MouseEvent.MOUSE_PRESSED) {
            handleMousePressed(model, e, outline);
        } else if (mouseEventType == MouseEvent.MOUSE_DRAGGED) {
            handleMouseDragged(model, e, outline);
        } else if (mouseEventType == MouseEvent.MOUSE_RELEASED) {
            handleMouseReleased(model, e, outline);
        } else if (mouseEventType == MouseEvent.MOUSE_CLICKED) {
            handleMouseClicked(model, e, outline);
        } else if (mouseEventType == MouseEvent.MOUSE_MOVED) {
            handleMouseMoved(model, e, outline);
        }
    }
}
