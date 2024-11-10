package ca.utoronto.utm.assignment2.paint;

public class Curve extends Shape {
    private String type = "Curve";
    public Curve(Point start) {
        super(start);
    }

    public void removePoint() {
        this.points.remove(points.size() - 1);
    }
    public void addPoint(Point point) {
        this.points.add(point);
    }
}
