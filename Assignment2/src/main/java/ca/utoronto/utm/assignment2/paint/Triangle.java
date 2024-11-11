package ca.utoronto.utm.assignment2.paint;

import ca.utoronto.utm.assignment2.paint.PaintModel;
import ca.utoronto.utm.assignment2.paint.Point;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.util.ArrayList;

public class Triangle extends Shape {
    private String type;
    public Triangle(Point start) {
        super(start);
    }

    @Override
    public String getType() {
        return "Triangle";
    }
    @Override
    public void removePoint() {this.points.remove(points.size() - 1);}
}



