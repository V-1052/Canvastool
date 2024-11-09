package ca.utoronto.utm.assignment2.paint;

import javafx.event.EventType;
import javafx.scene.input.MouseEvent;


public class CircleDrawingStrategy extends DrawingStrategy {
    public CircleDrawingStrategy() {
        super();
    }

    @Override
    public void handleMousePressed(PaintModel model, MouseEvent e) {
        System.out.println("Started Circle");
        Point center = new Point(e.getX(), e.getY());
        Circle circle = new Circle(center, 0);
        circle.setModel(model);
        circle.setThickness(model.getSize());
        circle.setOutline(model.getOutline());
        circle.setColor(model.getColor());
        model.addShape(circle);
    }

    @Override
    public void handleMouseDragged(PaintModel model, MouseEvent e) {
        Circle circle = (Circle) model.getLastShape();
        double radius = Math.sqrt(((model.getLastShape()).getStart().x - e.getX()) *
                (((Circle)model.getLastShape()).getStart().x - e.getX()) +
                (((Circle)model.getLastShape()).getStart().y - e.getY()) *
                        (((Circle)model.getLastShape()).getStart().y - e.getY()));
        circle.setRadius(radius);
    }
    @Override
    public void handleMouseReleased(PaintModel model, MouseEvent e) {
        System.out.println("Added Circle");
        Circle circle = (Circle) model.getLastShape();
    }

}
