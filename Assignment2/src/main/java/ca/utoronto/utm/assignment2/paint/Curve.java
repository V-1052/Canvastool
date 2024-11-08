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
    /*
    private Point controlpoint;

    public Curve(Point startpoint, Point endpoint, Point controlpoint) {
        super(startpoint);
        setEnd(endpoint);
        this.controlpoint = controlpoint;
    }
    public Curve(Point startpoint) {
        super(startpoint);
        this.controlpoint = new Point(0,0);
    }

    public void setControlPoint(Point controlpoint) {
        this.controlpoint = controlpoint;
    }
    public Point getControlPoint() {return controlpoint;}
}
*/