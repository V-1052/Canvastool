package ca.utoronto.utm.assignment2.paint;

import javafx.scene.paint.Color;

/**
 * Square is a shape. It allows user to draw a square on the canvas
 */
public class Square extends Shape{

    private double width;
    private double height;
    private String type = "Square";

    /**
     * Construct a new Square object
     * @param start
     */
    public Square(Point start) {
        super(start);
        points.add(new Point(0,0));
        this.width = 0;
        this.height = 0;
        update();
    }

    /**
     * Set the endpoint of the square
     * @param end
     */
    public void setEnd(Point end) {
        points.set(1,end);
        width = getEnd().x - getStart().x;
        height = getEnd().y - getStart().y;
        update();
    }

    /**
     *
     * @return the start point of the square
     */
    public Point getStart() {
        return points.get(0);
    }

    /**
     *
     * @return the end point of the square
     */
    public Point getEnd() {
        return points.get(1);
    }

    /**
     *
     * @returnthe width
     */
    public double getWidth() {
        return width;
    }

    /**
     *
     * @returnthe height
     */
    public double getHeight() {
        return height;
    }
}

