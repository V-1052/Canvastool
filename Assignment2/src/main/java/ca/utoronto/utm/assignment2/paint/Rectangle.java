package ca.utoronto.utm.assignment2.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Rectangle extends Shape{
    private double width;
    private double height;
    private Color color;

    public Rectangle(Point startpoint, Point endpoint, double width,
                     double height, Color color) {

        super(startpoint);
        this.color = color;
        setEnd(endpoint);
        width = getEnd().x - getStart().x;
        height = getEnd().y - getStart().y;
    }

    public Rectangle(Point startpoint) {
        super(startpoint);
        setEnd(new Point(0,0));
        this.width = 0;
        this.height = 0;
    }

    public void setEnd(Point endpoint) {
        if (points.size() > 1) {
            super.setEnd(endpoint);
        } else {
            addPoint(endpoint);
        }
        this.width = Math.abs(getStart().x - getEnd().x);
        this.height = Math.abs(getStart().y - getEnd().y);
        update();
    }
    public double GetWidth(){return width;}
//    public void SetWidth(double width){this.width = width;}
    public double GetHeight(){return height;}
//    public void SetHeight(double height){this.height = height;}
/*
    @Override
    public void draw(GraphicsContext g2d) {
        super.draw(g2d);
        double x = Math.min(this.getStart().x, this.getEnd().x);
        double y = Math.min(this.getStart().y, this.getEnd().y);
        double w = this.GetWidth();
        double h = this.GetHeight();
        g2d.fillRect(x, y, w, h);
    }
 */
}
