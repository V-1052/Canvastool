package ca.utoronto.utm.assignment2.paint;

public class Square extends Shape{
    private Point startpoint;
    private Point endpoint;
    private double width;
    private double height;

    public Square(Point start) {
        super(start);
        this.startpoint = start;
        this.endpoint = new Point(0,0);
        this.width = 0;
        this.height = 0;
    }
    public void setEnd(Point end) {
        width = getEnd().x - getStart().x;
        height = getEnd().y - getStart().y;
    }
    public Point getStart() {
        return points.get(0);
    }
    public Point getEnd() {
        return points.get(1);
    }
    public double getWidth() {
        return width;
    }
    public double getHeight() {
        return height;
    }
}

