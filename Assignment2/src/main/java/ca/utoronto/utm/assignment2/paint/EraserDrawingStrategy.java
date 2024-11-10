package ca.utoronto.utm.assignment2.paint;

import javafx.scene.input.MouseEvent;

public class EraserDrawingStrategy extends DrawingStrategy{
    public EraserDrawingStrategy() {
        super();
    }
    @Override
    public void handleMousePressed(PaintModel model, MouseEvent e) {
        System.out.println("Started Eraser");
        Point start = new Point(e.getX(), e.getY());
        Eraser eraser = new Eraser(start);
        eraser.setModel(model);
        eraser.setThickness(model.getSize());
        eraser.setOutline(model.getOutline());
        eraser.setColor(model.getColor());
        model.addShape(eraser);
    }

    @Override
    public void handleMouseDragged(PaintModel model, MouseEvent e) {
        Eraser eraser = (Eraser) model.getLastShape();
        eraser.addPoint(new Point(e.getX(), e.getY()));
    }
    @Override
    public void handleMouseReleased(PaintModel model, MouseEvent e) {
        System.out.println("Added Eraser");
    }
}
