package ca.utoronto.utm.assignment2.paint;

import javafx.event.EventType;
import javafx.scene.input.MouseEvent;

/**
 * CurveDrawingStrategy aims to handle mouse events when the mode is selected
 * and drawing a curve
 */
public class CurveDrawingStrategy extends DrawingStrategy {

    /**
     * Construct a new CurveDrawingStrategy
     */
    public CurveDrawingStrategy() {super();}

    /**
     * Construct a new curve
     * @param model
     * @param e
     */
    @Override
    public void handleMousePressed(PaintModel model, MouseEvent e) {
        System.out.println("Started Curve");

        Point start = new Point(e.getX(), e.getY());
        Curve curve = new Curve(start);

        curve.setThickness(model.getSize());
        curve.setModel(model);
        curve.setColor(model.getColor());
        model.addShape(curve);curve.update();

    }

    /**
     * update the curve
     * @param model
     * @param e
     */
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

    /**
     * Finish the curve
     * @param model
     * @param e
     */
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
