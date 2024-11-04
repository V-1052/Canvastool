package ca.utoronto.utm.assignment2.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

import java.awt.*;
import java.util.ArrayList;

public class Shape {
    static protected PaintModel model;
    protected ArrayList<Point> points= new ArrayList<Point>();
    public Shape(Point start) {points.add(start);}
    protected Color c;

    public Shape(Color c) {this.c = c;}

    public void setStart(Point start) {
        if (points.size() > 0) {
            points.set(0, start);
        } else {
            addPoint(start);
        }
    }

    public void setEnd(Point end) {if (points.size() > 1) {
        points.set(1,end);
    } else {
        addPoint(end);
    }
        update();
    }

    public void addPoint(Point point) {
        this.points.add(point);update();
    }
    public void removePoint() {this.points.remove(points.size() - 1);update();}
    public int getNumPoints() {return this.points.size();}
    public ArrayList<Point> getPoints() {
        return this.points;
    }
    public Point getStart() {return points.get(0);}
    public Point getEnd() {return points.get(1);}
    public void update(){model.update();}
    /*
    public void draw(GraphicsContext g2d) {
        g2d.setFill(this.c);
    }

     */
}
