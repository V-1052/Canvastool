package ca.utoronto.utm.assignment2.paint;

import javafx.scene.input.MouseEvent;

public class SquareDrawingStrategy extends DrawingStrategy {
    public SquareDrawingStrategy() {
        super();
    }
    @Override
    public void handleMousePressed(PaintModel model, MouseEvent e) {
        System.out.println("Started Square");
        Point start = new Point(e.getX(), e.getY());
        model.addShape(new Square(start));
    }
    @Override
    public void handleMouseDragged(PaintModel model, MouseEvent e) {
        model.getLastShape().setEnd(new Point(e.getX(), e.getY()));
    }
    @Override
    public void handleMouseReleased(PaintModel model, MouseEvent e) {
        if (model.getLastShape() != null) {
            System.out.println("Added Square");
        }
    }
}
