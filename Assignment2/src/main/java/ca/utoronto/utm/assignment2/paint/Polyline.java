package ca.utoronto.utm.assignment2.paint;

/**
 * Polyline is a shape that is composed of multiple line segments
 */
public class Polyline extends Shape{
    private String type = "Polyline";

    /**
     * Construct a new polyline object
     * @param start
     */
    public Polyline(Point start) {
        super(start);
    }
}
