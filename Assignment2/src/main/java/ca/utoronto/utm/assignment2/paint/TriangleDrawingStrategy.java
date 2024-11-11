package ca.utoronto.utm.assignment2.paint;

import javafx.event.EventType;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;

public class TriangleDrawingStrategy extends DrawingStrategy {

    @Override
    public void handleMousePressed(PaintModel model, MouseEvent e) {
        if (model.getLastShape() == null || model.getLastShape().getType()!=
                "Triangle" || model.getLastShape().getNumPoints() == 3){
            Point start = new Point(e.getX(), e.getY());
            System.out.println("Started Triangle");
            Triangle triangle = new Triangle(start);
            triangle.setModel(model);
            triangle.setThickness(model.getSize());
            triangle.setColor(model.getColor());
            triangle.setOutline(model.getOutline());
            model.addShape(triangle);

        }
        else{
            Point start = new Point(e.getX(), e.getY());
            Triangle triangle = (Triangle) model.getLastShape();
            triangle.addPoint(start);

        }
    }
    @Override
    public void handleMouseDragged(PaintModel model, MouseEvent e) {
        if (model.getLastShape().getType() ==
                "Triangle" && model.getLastShape().getNumPoints() == 1){
        Point start = new Point(e.getX(), e.getY());
        Triangle triangle = (Triangle) model.getLastShape();
        triangle.addPoint(start);
    }else{
            Point start = new Point(e.getX(), e.getY());
            Triangle triangle = (Triangle) model.getLastShape();
            triangle.removePoint();
            triangle.addPoint(start);
        }
    }

    @Override
    public void handleMouseReleased(PaintModel model, MouseEvent e) {
        if (model.getLastShape().getType() ==
                "Triangle" && model.getLastShape().getNumPoints() == 3){
            Point start = new Point(e.getX(), e.getY());
            Triangle triangle = (Triangle) model.getLastShape();
            triangle.removePoint();
            triangle.addPoint(start);
            System.out.println("Added Triangle");
        }
    }

    @Override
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
