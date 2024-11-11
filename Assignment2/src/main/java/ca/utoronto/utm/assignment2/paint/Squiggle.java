package ca.utoronto.utm.assignment2.paint;

import javafx.scene.paint.Color;

/**
 * Squiggle is a line composed of points. It is basically just random drawings
 */
public class Squiggle extends Shape{

    /**
     * Construct a new line
     * @param start
     */
    public Squiggle(Point start) {
        super(start);
        this.setType("Squiggle");
    }
}
