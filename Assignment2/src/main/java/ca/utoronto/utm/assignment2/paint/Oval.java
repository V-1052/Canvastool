package ca.utoronto.utm.assignment2.paint;

import javafx.scene.paint.Color;

/**
 * Oval allows users to draw ovals on the canvas
 */
public class Oval extends Shape{
    private String type = "Oval";

    /**
     * Construct a new instance of oval
     * @param start the top left corner of the shape
     * @param end the bottom right corner of the shape
     */
    public Oval(Point start, Point end) {
        super(start);
        setEnd(end);
    }

}
