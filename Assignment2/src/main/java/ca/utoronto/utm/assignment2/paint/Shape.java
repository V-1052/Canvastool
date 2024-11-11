package ca.utoronto.utm.assignment2.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

import java.awt.*;
import java.io.Serializable;
import java.util.ArrayList;

/**
 * Shape is an elementary component of the canvas
 */
public class Shape {
    protected PaintModel model;
    protected ArrayList<Point> points= new ArrayList<Point>();
    private boolean outline=false;
    private Color color=Color.BLACK;
    private int thickness=1;
    private String type;


    /**
     * Construct a new shape
     * @param start
     */
    public Shape(Point start) {
        points.add(start);
    }

    /**
     * set the start point
     * @param start
     */
    public void setStart(Point start) {
        if (points.size() > 0) {
            points.set(0, start);
        } else {
            addPoint(start);
        }
    }

    /**
     * set the end point
     * @param end
     */
    public void setEnd(Point end) {if (points.size() > 1) {
        points.set(1,end);
    } else {
        addPoint(end);
    }
        update();
    }

    /**
     * add a new point into points
     * @param point
     */
    public void addPoint(Point point) {
        this.points.add(point);update();
    }

    /**
     * remove the last point in points
     */
    public void removePoint() {this.points.remove(points.size() - 1);update();}

    /**
     *
     * @return the number of the points
     */
    public int getNumPoints() {return this.points.size();}

    /**
     *
     * @return the points
     */
    public ArrayList<Point> getPoints() {
        return this.points;
    }

    /**
     *
     * @return the start point
     */
    public Point getStart() {return points.get(0);}

    /**
     *
     * @return the end point
     */
    public Point getEnd() {return points.get(1);}

    /**
     * update any changes
     */
    public void update() {
        if (model != null) {
            model.update();
        }
    }

    /**
     * set drawing mode is outline or not
     * @param outline
     */
    public void setOutline(boolean outline) {this.outline = outline;}

    /**
     *
     * @return true if drawing outline
     */
    public boolean getOutline() {return outline;}

    /**
     * set the current color
     * @param color
     */
    public void setColor(Color color) {this.color = color;}

    /**
     *
     * @return the current color
     */
    public Color getColor() {return color;}

    /**
     * set the thickness
     * @param thickness
     */
    public void setThickness(int thickness) {this.thickness = thickness;}

    /**
     *
     * @return the thickness
     */
    public int getThickness() {return thickness;}

    /**
     * set the model
     * @param model
     */
    public void setModel(PaintModel model) {
        this.model = model;
    }

    /**
     *
     * @return the current drawing mode
     */
    public String getType() {return type;}

    /**
     * Set the type
     * @param type
     */
    public void setType(String type) {this.type = type;}
}
