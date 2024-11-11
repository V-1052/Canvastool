package ca.utoronto.utm.assignment2.paint;

import javafx.scene.input.MouseEvent;

/**
 * SquareDrawingStrategy allows the users to draw a square under square mode
 */
public class SquareDrawingStrategy extends DrawingStrategy {

    /**
     * Construct a new SquareDrawingStrategy
     */
    public SquareDrawingStrategy() {
        super();
    }

    /**
     * Add a new square
     * @param model
     * @param e
     */
    @Override
    public void handleMousePressed(PaintModel model, MouseEvent e) {
        System.out.println("Started Square");
        Point start = new Point(e.getX(), e.getY());
        Square square = new Square(start);
        square.setModel(model);
        square.setThickness(model.getSize());
        square.setOutline(model.getOutline());
        square.setColor(model.getColor());
        model.addShape(square);
    }

    /**
     * Update the square
     * @param model
     * @param e
     */
    @Override
    public void handleMouseDragged(PaintModel model, MouseEvent e) {
        model.getLastShape().setEnd(new Point(e.getX(), e.getY()));
    }

    /**
     * Finish the square
     * @param model
     * @param e
     */
    @Override
    public void handleMouseReleased(PaintModel model, MouseEvent e) {
        if (model.getLastShape() != null) {
            System.out.println("Added Square");
        }
    }
}
