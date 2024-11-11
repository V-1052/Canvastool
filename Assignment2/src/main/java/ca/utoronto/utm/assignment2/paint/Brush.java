package ca.utoronto.utm.assignment2.paint;

/**
 * Brush is a tool that allows user to quickly fill in color on a large scale.
 * @author songboy3
 *
 */
public class Brush extends Shape{
    private String type;
    /**
     * Construct a new instance of brush
     * @param p the starting point
     */
    public Brush(Point p) {
        super(p);
        type = "Brush";
    }
}
