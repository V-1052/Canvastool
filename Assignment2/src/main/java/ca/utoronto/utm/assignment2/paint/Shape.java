package ca.utoronto.utm.assignment2.paint;

public abstract class Shape {
    private Point startpoint;
    private Point endpoint;
    private double width;
    private double height;

    public Shape(Point start) {
        this.startpoint = start;
    }
    public void setEnd(Point end) {
        this.endpoint = end;
        width = end.x - startpoint.x;
        height = end.y - startpoint.y;
    }
    public Point getStart() {
        return startpoint;
    }
    public Point getEnd() {
        return endpoint;
    }
}
