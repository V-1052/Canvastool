package ca.utoronto.utm.assignment2.paint;

import javafx.scene.paint.Color;

public class Oval extends Shape{
    private String type = "Oval";
    public Oval(Point start, Point end) {
        super(start);
        setEnd(end);
    }

}
