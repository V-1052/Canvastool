package ca.utoronto.utm.assignment2.paint;

import javafx.scene.paint.Color;

public class Square extends Shape{

    private double width;
    private double height;
    private String type = "Square";
    public Square(Point start) {
        super(start);
        points.add(new Point(0,0));
        this.width = 0;
        this.height = 0;
        update();
    }
    public void setEnd(Point end) {
        points.set(1,end);
        width = getEnd().x - getStart().x;
        height = getEnd().y - getStart().y;
        update();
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

