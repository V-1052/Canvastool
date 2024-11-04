package ca.utoronto.utm.assignment2.paint;

import javafx.event.EventType;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;

public class TriangleDrawingStrategy extends DrawingStrategy {
    private boolean newTriangle=true;
    public TriangleDrawingStrategy() {
        super();
        newTriangle=true;
    }
    @Override
    public void handleMousePressed(PaintModel model, MouseEvent e, boolean outline) {}
    @Override
    public void handleMouseDragged(PaintModel model, MouseEvent e, boolean outline) {}
    @Override
    public void handleMouseReleased(PaintModel model, MouseEvent e, boolean outline) {}

    public void handleMouseClicked(PaintModel model, MouseEvent e, boolean outline) {
        Point start = new Point(e.getX(), e.getY());
        Shape s = model.getLastShape();
        if (e.getButton() == MouseButton.PRIMARY && newTriangle) {
            System.out.println("Started Triangle (Right click to cancel)");
            Triangle triangle = new Triangle(start);
            triangle.addPoint(start);
            triangle.setColor(model.getColor());
            triangle.setOutline(outline);
            model.addShape(triangle);
            newTriangle=false;
        }
        else if (e.getButton() == MouseButton.PRIMARY && s.getNumPoints()!=3) {
            s.addPoint(start);
        }
        else if (e.getButton() == MouseButton.PRIMARY && s.getNumPoints()==3){
            newTriangle=true;
        }
        else if (e.getButton() == MouseButton.SECONDARY && !newTriangle) {
            model.removeLastShape();
            newTriangle=true;
            System.out.println("Cancelled Triangle");
        }
    }
    public void handleMouseMoved(PaintModel model, MouseEvent e, boolean outline) {
        if (!newTriangle){
            Shape triangle = model.getLastShape();
            triangle.removePoint();
            triangle.addPoint(new Point(e.getX(), e.getY()));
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
