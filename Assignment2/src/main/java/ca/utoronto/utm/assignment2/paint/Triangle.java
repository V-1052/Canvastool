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

public class Triangle {

    private ArrayList<Point> points;

    public Triangle(Point start) {
        this.points = new ArrayList<>();
        this.points.add(start);
    }

    public void addPoint(Point point) {
        this.points.add(point);
    }
    public void removePoint() {
        this.points.remove(points.size() - 1);
    }
    public int getNumPoints() {
        return this.points.size();
    }

    public ArrayList<Point> getPoints() {
        return this.points;
    }
}



