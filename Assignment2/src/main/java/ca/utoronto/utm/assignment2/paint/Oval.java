package ca.utoronto.utm.assignment2.paint;

public class Oval {
    private Point topLeft;
    private Point bottomRight;
    public Oval(Point topLeft, Point bottomRight) {
        this.topLeft = topLeft;
        this.bottomRight = bottomRight;
    }
    public Point getTopLeft() {
        return topLeft;
    }
    public Point getBottomRight() {
        return bottomRight;
    }
}
