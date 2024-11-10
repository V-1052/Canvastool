package ca.utoronto.utm.assignment2.paint;

import javafx.scene.input.MouseEvent;

public class BrushDrawingStrategy extends DrawingStrategy {
    public BrushDrawingStrategy() {
        super();
    }
    @Override
    public void handleMousePressed(PaintModel model, MouseEvent e) {
        System.out.println("Started Brush");
        Point start = new Point(e.getX(), e.getY());
        Brush brush = new Brush(start);
        brush.setModel(model);
        brush.setThickness(model.getSize());
        brush.setOutline(model.getOutline());
        brush.setColor(model.getColor());
        model.addShape(brush);
    }

    @Override
    public void handleMouseDragged(PaintModel model, MouseEvent e) {
        Brush brush = (Brush) model.getLastShape();
        brush.addPoint(new Point(e.getX(), e.getY()));
    }
    @Override
    public void handleMouseReleased(PaintModel model, MouseEvent e) {
        System.out.println("Added Brush");
    }
}
