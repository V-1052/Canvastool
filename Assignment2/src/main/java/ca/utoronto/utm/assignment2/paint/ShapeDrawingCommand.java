package ca.utoronto.utm.assignment2.paint;

import javafx.scene.canvas.GraphicsContext;

import java.util.ArrayList;

/**
 *
 */
public class ShapeDrawingCommand implements Command {
    private Shape shape;
    static private PaintModel model;
    static private GraphicsContext g2d;

    /**
     * Construct a new ShapeDrawingCommand
     * @param shape
     */
    public ShapeDrawingCommand(Shape shape) {
        this.shape = shape;
    }

    /**
     * return the shape
     * @return
     */
    public Shape getShape() {return shape;}

    /**
     * set the current model
     * @param model
     */
    public static void setModel(PaintModel model) {
        ShapeDrawingCommand.model = model;
        g2d = model.getG2d();
    }


    /**
     * execute the command
     */

    @Override
    public void execute() {
        GraphicsContext g2d = ShapeDrawingCommand.g2d;
        g2d.setLineWidth(shape.getThickness());
        g2d.setFill(shape.getColor());
        g2d.setStroke(shape.getColor());
        if (shape.getType().equals("Circle")) {
            double x = shape.getStart().x;
            double y = shape.getStart().y;
            double radius = ((Circle)shape).getRadius();
            if (shape.getOutline()){
                g2d.strokeOval(x - radius, y - radius, 2 * radius, 2 * radius);
            }else {
                g2d.fillOval(x - radius, y - radius, radius * 2, radius * 2);
            }
        }
        else if(shape.getType().equals("Rectangle")){
            Rectangle r = (Rectangle)shape;
            double x = Math.min(r.getStart().x, r.getEnd().x);
            double y = Math.min(r.getStart().y, r.getEnd().y);
            double w = r.GetWidth();
            double h = r.GetHeight();
            if (shape.getOutline()){
                g2d.strokeRect(x, y, w, h);
            } else {
                g2d.fillRect(x, y, w, h);
            }
        }
        else if(shape.getType().equals("Square")){
            Square s = (Square)shape;
            double x = Math.min(s.getStart().x, s.getEnd().x);
            double y = Math.min(s.getStart().y, s.getEnd().y);
            double w = s.getWidth();
            double h = s.getHeight();
            double side = Math.abs(Math.max(Math.abs(w),Math.abs(h)));
            if(w>0 && h>0 && shape.getOutline()) {
                g2d.strokeRect(s.getStart().x,  s.getStart().y, side, side);
            }
            else if(w>0 && h>0 && !shape.getOutline()) {
                g2d.fillRect(s.getStart().x,  s.getStart().y, side, side);
            }
            else if(w>0 && h<0 && shape.getOutline()) {
                g2d.strokeRect(s.getStart().x,  s.getStart().y-side, side, side);
            }
            else if(w>0 && h<0 && !shape.getOutline()) {
                g2d.fillRect(s.getStart().x,  s.getStart().y-side, side, side);
            }
            else if(w<0 && h>0 && shape.getOutline()){
                g2d.strokeRect(s.getStart().x-side,  s.getStart().y, side, side);
            }
            else if(w<0 && h>0 && !shape.getOutline()){
                g2d.fillRect(s.getStart().x-side,  s.getStart().y, side, side);
            }
            else if(w<0 && h<0 && shape.getOutline()) {
                g2d.strokeRect(s.getStart().x-side,  s.getStart().y-side, side, side);
            }
            else if(w<0 && h<0 && !shape.getOutline()){
                g2d.fillRect(s.getStart().x-side,  s.getStart().y-side, side, side);
            }
        }
        else if(shape.getType().equals("Oval")){
            Oval oval = (Oval)shape;
            double x = Math.min(oval.getStart().x, oval.getEnd().x);
            double y = Math.min(oval.getStart().y, oval.getEnd().y);
            double w = Math.abs(oval.getStart().x - oval.getEnd().x);
            double h = Math.abs(oval.getStart().y - oval.getEnd().y);
            if (shape.getOutline()){
                g2d.strokeOval(x, y, w, h);
            } else {
                g2d.fillOval(x, y, w, h);
            }
        }
        else if(shape.getType().equals("Triangle")){
            Triangle triangle = (Triangle)shape;
            if ((triangle.getNumPoints()==1)){
                ArrayList<Point> triangles = triangle.getPoints();
                g2d.fillRect(triangles.get(0).x, triangles.get(0).y, 1, 1);
            }
            else if (triangle.getNumPoints()==2) {
                ArrayList<Point> triangles = triangle.getPoints();
                g2d.strokeLine(triangles.get(0).x, triangles.get(0).y,
                        triangles.get(1).x ,triangles.get(1).y);
            }
            else if (triangle.getNumPoints()==3 && triangle.getOutline()){
                ArrayList<Point> triangles = triangle.getPoints();
                g2d.strokePolygon(new double[]{triangles.get(0).x,
                                triangles.get(1).x, triangles.get(2).x},
                        new double[]{triangles.get(0).y,
                                triangles.get(1).y, triangles.get(2).y}, 3);
            }
            else if(triangle.getNumPoints()==3 && !triangle.getOutline()) {
                ArrayList<Point> triangles = triangle.getPoints();
                g2d.fillPolygon(new double[]{triangles.get(0).x,
                                triangles.get(1).x, triangles.get(2).x},
                        new double[]{triangles.get(0).y,
                                triangles.get(1).y, triangles.get(2).y}, 3);
            }
        }
        else if(shape.getType().equals("Squiggle")){
            Squiggle squiggle = (Squiggle)shape;
            ArrayList<Point> points = squiggle.getPoints();
            for (int i = 0; i < points.size() - 1; i++) {
                if (points.get(i).x != -1 && points.get(i).y != -1
                        && points.get(i + 1).x != -1 && points.get(i + 1).y != -1) {
                    Point p1 = points.get(i);
                    Point p2 = points.get(i + 1);
                    g2d.strokeLine(p1.x, p1.y, p2.x, p2.y);
                }
            }
        }
        else if(shape.getType().equals("Polyline")){
            Polyline polyline = (Polyline)shape;
            ArrayList<Point> points = polyline.getPoints();
            for (int i = 0; i < points.size() - 1; i++) {
                if (points.get(i).x != -1 && points.get(i).y != -1
                        && points.get(i + 1).x != -1 && points.get(i + 1).y != -1) {
                    Point p1 = points.get(i);
                    Point p2 = points.get(i + 1);
                    g2d.strokeLine(p1.x, p1.y, p2.x, p2.y);
                }
            }
        }
        else if(shape.getType().equals("Curve")){//instanceof should be changed
            Curve curve = (Curve)shape;
            ArrayList<Point> points = curve.getPoints();

            if (points.size() <= 2){
                Point p1 = points.get(0);
                g2d.strokeLine(p1.x, p1.y, p1.x, p1.y);
            }

            if (points.size() > 2) {
                Point startPoint = points.get(0);
                Point controlPoint = points.get(1);
                Point endPoint = points.get(2);
                double prevX = startPoint.x;
                double prevY = startPoint.y;
                double tStep = 0.01;

                for (double t = tStep; t <= 1.0; t += tStep) {
                    double x = Math.pow(1 - t, 2) * startPoint.x + 2 * (1 - t) * t * controlPoint.x + Math.pow(t, 2) * endPoint.x;
                    double y = Math.pow(1 - t, 2) * startPoint.y + 2 * (1 - t) * t * controlPoint.y + Math.pow(t, 2) * endPoint.y;

                    g2d.strokeLine(prevX, prevY, x, y);
                    prevX = x;
                    prevY = y;
                }
            }
        }else if (shape.getType().equals("Brush")) {
            Brush brush = (Brush) shape;
            ArrayList<Point> points = brush.getPoints();
            for (Point p : points) {
                g2d.fillOval(p.x - 2 * shape.getThickness(), p.y - 2 * shape.getThickness(),
                        4 * shape.getThickness(), 4 * shape.getThickness());
            }
        } else if (shape.getType().equals("Eraser")) {
            Eraser eraser = (Eraser) shape;
            ArrayList<Point> points = eraser.getPoints();
            for (Point p : points) {
                g2d.clearRect(p.x - 2 * shape.getThickness(), p.y - 2 * shape.getThickness(),
                        4 * shape.getThickness(), 4 * shape.getThickness());
            }
        }
    }

}
