package ca.utoronto.utm.assignment2.paint;

import javafx.event.EventType;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;

/**
 * TriangleDrawingStrategy aims to handle the mouse events under mode Triangle
 */
public class TriangleDrawingStrategy extends DrawingStrategy {

    /**
     * add a new triangle, update it if it already exists
     * @param model
     * @param e
     */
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

    /**
     * Update the triangle
     * @param model
     * @param e
     */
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

    /**
     * Add a triangle
     * @param model
     * @param e
     */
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

}
