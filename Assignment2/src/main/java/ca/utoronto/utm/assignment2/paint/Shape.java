package ca.utoronto.utm.assignment2.paint;

import java.util.ArrayList;

public abstract class Shape {
    protected ArrayList<Point> points = new ArrayList<Point>();//Points for this shape
    public Shape(Point start) {
        this.points.add(start);
    }
    public void removePoint() {
        this.points.remove(points.size() - 1);
    }
    public void setEnd(Point end) {
        this.points.add(end);
    }
    public Point getStart() {
        return points.get(0);
    }
    public Point getEnd() {
        return points.get(1);
    }

    public int getNumPoints() {
        return this.points.size();
    }

    public ArrayList<Point> getPoints() {
        return this.points;
    }
}
