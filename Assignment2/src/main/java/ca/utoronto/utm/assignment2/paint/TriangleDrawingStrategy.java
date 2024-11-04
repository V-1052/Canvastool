package ca.utoronto.utm.assignment2.paint;

import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

public class TriangleDrawingStrategy extends DrawingStrategy {
    public TriangleDrawingStrategy() {
        super();
    }
    @Override
    public void handleMousePressed(PaintModel model, MouseEvent e, boolean outline) {
        Point start = new Point(e.getX(), e.getY());
        Shape s = model.getLastShape();
        if (!(s instanceof Triangle)||s.getNumPoints()==3) {
            System.out.println("Started Triangle");
            model.addShape(new Triangle(start));
        }
        else {
            s.addPoint(start);
        }
    }
    @Override
    public void handleMouseDragged(PaintModel model, MouseEvent e, boolean outline) {
        Point start = new Point(e.getX(), e.getY());
        Shape s = model.getLastShape();
        if(s.getNumPoints()==1){
            s.addPoint(start);
        }
        else {
            s.removePoint();
            s.addPoint(start);
        }
    }
    @Override
    public void handleMouseReleased(PaintModel model, MouseEvent e, boolean outline) {
            Point start = new Point(e.getX(), e.getY());
            Shape s = model.getLastShape();
            s.removePoint();
            s.addPoint(start);
            if(s.getNumPoints()==3){
                System.out.println("Added Triangle");
            }
    }
}
