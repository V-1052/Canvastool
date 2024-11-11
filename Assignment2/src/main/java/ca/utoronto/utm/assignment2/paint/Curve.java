package ca.utoronto.utm.assignment2.paint;

/**
 * The class Curve allows users to draw curves
 */
public class Curve extends Shape {

    /**
     * Construct a new curve
     * @param start
     */
    public Curve(Point start) {
        super(start);
        this.setType("Curve");
    }

    /**
     * remove the last point
     */
    public void removePoint() {
        this.points.remove(points.size() - 1);
    }

    /**
     * add a new point to the curve
     * @param point
     */
    public void addPoint(Point point) {
        this.points.add(point);
    }
}
