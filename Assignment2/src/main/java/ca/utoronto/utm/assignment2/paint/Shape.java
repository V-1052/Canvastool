package ca.utoronto.utm.assignment2.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

import java.awt.*;
import java.io.Serializable;
import java.util.ArrayList;


public class Shape {
    protected PaintModel model;
    protected ArrayList<Point> points= new ArrayList<Point>();
    private boolean outline=false;
    private Color color=Color.BLACK;
    private int thickness=1;
    private String type;


    public Shape(Point start) {
        points.add(start);
    }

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
    public void update() {
        if (model != null) {
            model.update();
        }
    }

    public void setOutline(boolean outline) {this.outline = outline;}
    public boolean getOutline() {return outline;}

    public void setColor(Color color) {this.color = color;}
    public Color getColor() {return color;}
    public void setThickness(int thickness) {this.thickness = thickness;}
    public int getThickness() {return thickness;}
    public void setModel(PaintModel model) {
        this.model = model;
    }
    public String getType() {return type;}

}
