package ca.utoronto.utm.assignment2.paint;

import javafx.event.EventType;
import javafx.scene.input.MouseEvent;

public class CurveDrawingStrategy extends DrawingStrategy {
    public CurveDrawingStrategy() {super();}

    @Override
    public void handleMousePressed(PaintModel model, MouseEvent e) {
        System.out.println("Started Curve");

        Point start = new Point(e.getX(), e.getY());
        Curve curve = new Curve(start);

        curve.setThickness(model.getSize());
        curve.setModel(model);
        curve.setColor(model.getColor());
        curve.update();
        model.addShape(curve);

    }
    @Override
    public void handleMouseDragged(PaintModel model, MouseEvent e) {
        Curve c = (Curve)model.getLastShape();


        if (c.getStart()!=null) {
            Point start = c.getPoints().get(0);
            if (c.getPoints().size() > 2) {

                c.removePoint();
                c.removePoint();
                c.update();
            }
            c.addPoint(new Point((start.x + e.getX())/2,  (start.y-e.getY())));
            c.addPoint(new Point(e.getX(),e.getY()));
            c.update();

        }

    }
    @Override
    public void handleMouseReleased(PaintModel model, MouseEvent e) {
        Curve c = (Curve)model.getLastShape();
        if (c.getStart()!=null) {
            Point start = c.getPoints().get(0);
            if (c.getPoints().size() > 2) {
                c.removePoint();
                c.removePoint();
                c.update();
            }
            c.addPoint(new Point((start.x + e.getX()) / 2, (start.y - e.getY())));
            c.addPoint(new Point(e.getX(), e.getY()));
            c.update();
            System.out.println("Added Curve");
        }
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
