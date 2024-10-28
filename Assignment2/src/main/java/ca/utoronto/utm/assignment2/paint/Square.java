package ca.utoronto.utm.assignment2.paint;

public class Square{
    private Point startpoint;
    private Point endpoint;
    private double width;
    private double height;

    public Square(Point start) {
        this.startpoint = start;
        this.endpoint = new Point(0,0);
        this.width = 0;
        this.height = 0;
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
    public double getWidth() {
        return width;
    }
    public double getHeight() {
        return height;
    }
}

