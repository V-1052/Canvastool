package ca.utoronto.utm.assignment2.paint;

/**
 * Eraser allows the user to clear the canvas and wipe off the drawings
 */
public class Eraser extends Shape{

    /**
     * Construct a new eraser
     * @param p
     */
    public Eraser(Point p) {
        super(p);
        this.setType("Eraser");
    }
}
