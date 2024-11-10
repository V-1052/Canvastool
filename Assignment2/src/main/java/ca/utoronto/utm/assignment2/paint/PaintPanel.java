package ca.utoronto.utm.assignment2.paint;
import javafx.scene.canvas.Canvas;
import javafx.event.EventHandler;
import javafx.event.EventType;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;

import java.util.ArrayList;
import java.util.Observable;
import java.util.Observer;

public class PaintPanel extends Canvas implements EventHandler<MouseEvent>, Observer {
    private DrawingStrategy currentStrategy;
    private String mode = "Circle";
    private PaintModel model;

    public PaintPanel(PaintModel model) {
        super(300, 300);
        this.model = model;
        this.model.addObserver(this);
        this.currentStrategy = DrawingStrategyFactory.getStrategy(mode);

        this.addEventHandler(MouseEvent.MOUSE_PRESSED, this);
        this.addEventHandler(MouseEvent.MOUSE_RELEASED, this);
        this.addEventHandler(MouseEvent.MOUSE_MOVED, this);
        this.addEventHandler(MouseEvent.MOUSE_CLICKED, this);
        this.addEventHandler(MouseEvent.MOUSE_DRAGGED, this);
    }

    public void setModel(PaintModel model) {
        this.model = model;
    }

    /**
     * Controller aspect of this
     */
    public void setMode(String mode) {
        this.mode = mode;
        this.currentStrategy = DrawingStrategyFactory.getStrategy(mode);
        System.out.println(this.mode);
    }

    public void setColor(Color color) {
        model.setColor(color);
    }

    @Override
    public void handle(MouseEvent mouseEvent) {
        // Later when we learn about inner classes...
        // https://docs.oracle.com/javafx/2/events/DraggablePanelsExample.java.htm

        EventType<MouseEvent> mouseEventType = (EventType<MouseEvent>) mouseEvent.getEventType();

        currentStrategy.handle(model, mouseEvent);
        // "Circle", "Rectangle", "Square", "Squiggle", "Polyline"
        /*
        switch (this.mode) {
            case "Circle":

                if (mouseEventType.equals(MouseEvent.MOUSE_PRESSED)) {
                    System.out.println("Started Circle");
                    Point centre = new Point(mouseEvent.getX(), mouseEvent.getY());

                    this.model.addShape(new Circle(centre, 0));

                } else if (mouseEventType.equals(MouseEvent.MOUSE_DRAGGED)) {
                    double radius = Math.sqrt(((this.model.getLastShape()).getStart().x - mouseEvent.getX()) *
                            (((Circle)this.model.getLastShape()).getStart().x - mouseEvent.getX()) +
                            (((Circle)this.model.getLastShape()).getStart().y - mouseEvent.getY()) *
                                    (((Circle)this.model.getLastShape()).getStart().y - mouseEvent.getY()));
                    ((Circle)this.model.getLastShape()).setRadius(radius);
                } else if (mouseEventType.equals(MouseEvent.MOUSE_MOVED)) {

                } else if (mouseEventType.equals(MouseEvent.MOUSE_RELEASED)) {
                    if (((Circle)this.model.getLastShape()) != null) {
                        System.out.println("Added Circle");
                    }
                }

                break;
            case "Rectangle":
                if (mouseEventType.equals(MouseEvent.MOUSE_PRESSED)) {
                    System.out.println("Started Rectangle");
                    Point start = new Point(mouseEvent.getX(), mouseEvent.getY());
                    this.model.addShape(new Rectangle(start));

                } else if (mouseEventType.equals(MouseEvent.MOUSE_DRAGGED)) {
                    this.model.getLastShape().setEnd(new Point(mouseEvent.getX(),
                            mouseEvent.getY()));

                } else if (mouseEventType.equals(MouseEvent.MOUSE_RELEASED)) {
                    if ( this.model.getLastShape()!= null) {
                        System.out.println("Added Rectangle");
                    }
                }

                break;
            case "Square":
                if (mouseEventType.equals(MouseEvent.MOUSE_PRESSED)) {
                    System.out.println("Started Square");
                    Point start = new Point(mouseEvent.getX(), mouseEvent.getY());
                    this.model.addShape(new Square(start));
                } else if (mouseEventType.equals(MouseEvent.MOUSE_DRAGGED)) {
                    this.model.getLastShape().setEnd(new Point(mouseEvent.getX(),
                            mouseEvent.getY()));
                } else if (mouseEventType.equals(MouseEvent.MOUSE_MOVED)) {

                } else if (mouseEventType.equals(MouseEvent.MOUSE_RELEASED)) {
                    if (this.model.getLastShape() != null) {
                        System.out.println("Added Square");
                    }
                }

                break;
            case "Squiggle":
                if (mouseEventType.equals(MouseEvent.MOUSE_DRAGGED)) {
                    this.model.addPoint(new Point(mouseEvent.getX(), mouseEvent.getY()));
                } else if (mouseEventType.equals(MouseEvent.MOUSE_RELEASED)) {
                    this.model.addPoint(new Point(-1, -1));
                }
                break;
            case "Polyline":
                break;
            case "Oval":
                if (mouseEventType.equals(MouseEvent.MOUSE_PRESSED)) {
                    System.out.println("Started Oval");
                    this.model.addShape(new Oval(new Point(mouseEvent.getX(), mouseEvent.getY()),
                            new Point(mouseEvent.getX(), mouseEvent.getY())));
                } else if (mouseEventType.equals(MouseEvent.MOUSE_DRAGGED)) {
                    model.getLastShape().setEnd(new Point(mouseEvent.getX(), mouseEvent.getY()));
                } else if (mouseEventType.equals(MouseEvent.MOUSE_RELEASED)) {
                    System.out.println("Added Oval");
                }
                break;
            case "Triangle":
                if (mouseEventType.equals(MouseEvent.MOUSE_PRESSED)) {
                    Point start = new Point(mouseEvent.getX(), mouseEvent.getY());
                    Shape s = this.model.getLastShape();
                    if (!(s instanceof Triangle)||s.getNumPoints()==3) {
                        System.out.println("Started Triangle");
                        model.addShape(new Triangle(start));
                    }
                    else {
                        s.addPoint(start);
                    }
                } else if (mouseEventType.equals(MouseEvent.MOUSE_DRAGGED)) {
                    Point start = new Point(mouseEvent.getX(), mouseEvent.getY());
                    Shape s = this.model.getLastShape();
                    if(s.getNumPoints()==1){
                        s.addPoint(start);
                    }
                    else {
                        s.removePoint();
                        s.addPoint(start);
                    }
                } else if (mouseEventType.equals(MouseEvent.MOUSE_RELEASED)) {
                    Point start = new Point(mouseEvent.getX(), mouseEvent.getY());
                    Shape s = this.model.getLastShape();
                    s.removePoint();
                    s.addPoint(start);
                    if(s.getNumPoints()==3){
                        System.out.println("Added Triangle");
                        }
                    }
                break;
            default:
                break;


        }
        */
    }

    public void update(Observable o, Object arg) {

        GraphicsContext g2d = this.getGraphicsContext2D();
        g2d.clearRect(0, 0, this.getWidth(), this.getHeight());
        // Draw Lines
        /*
        ArrayList<Point> points = this.model.getPoints();

        g2d.setFill(this.color);
        for (int i = 0; i < points.size() - 1; i++) {
            if (points.get(i).x != -1 && points.get(i).y != -1
                    && points.get(i + 1).x != -1 && points.get(i + 1).y != -1) {
                Point p1 = points.get(i);
                Point p2 = points.get(i + 1);
                g2d.strokeLine(p1.x, p1.y, p2.x, p2.y);
            }

        }
        */
        ArrayList<Shape> shapes = this.model.getShapes();

        //System.out.println(shapes.size());
        for (Shape shape : shapes){
            g2d.setFill(shape.getColor());
            g2d.setStroke(shape.getColor());
            g2d.setLineWidth(shape.getThickness());
            if (shape instanceof Circle) {
                //System.out.println(shape.getColor().toString());
                //g2d.setFill(shape.getColor());
                double x = shape.getStart().x;
                double y = shape.getStart().y;
                double radius = ((Circle)shape).getRadius();
                if (shape.getOutline()){
                    g2d.strokeOval(x - radius, y - radius, 2 * radius, 2 * radius);
                }else {
                    g2d.fillOval(x - radius, y - radius, radius * 2, radius * 2);
                }
            }
            else if(shape instanceof Rectangle){
                //g2d.setFill(shape.getColor());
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
            else if(shape instanceof Square){
                //g2d.setFill(shape.getColor());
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
            else if(shape instanceof Oval){
                //g2d.setFill(shape.getColor());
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
            else if(shape instanceof Triangle){
                //g2d.setFill(shape.getColor());
                Triangle triangle = (Triangle)shape;
                if (triangle.getNumPoints()==2) {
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
                else {
                    ArrayList<Point> triangles = triangle.getPoints();
                    g2d.fillPolygon(new double[]{triangles.get(0).x,
                                    triangles.get(1).x, triangles.get(2).x},
                            new double[]{triangles.get(0).y,
                                    triangles.get(1).y, triangles.get(2).y}, 3);
                }
            }
            else if(shape instanceof Squiggle | shape instanceof Polyline){
                //g2d.setFill(shape.getColor());
                Shape linesegment = shape;
                ArrayList<Point> points = linesegment.getPoints();
                for (int i = 0; i < points.size() - 1; i++) {
                    if (points.get(i).x != -1 && points.get(i).y != -1
                            && points.get(i + 1).x != -1 && points.get(i + 1).y != -1) {
                        Point p1 = points.get(i);
                        Point p2 = points.get(i + 1);
                        g2d.strokeLine(p1.x, p1.y, p2.x, p2.y);
                    }
                }
            }
            /*else if(shape instanceof Polyline){
                //g2d.setFill(shape.getColor());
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

             */
            else if(shape instanceof Curve){//instanceof should be changed
                Curve curve = (Curve)shape;
                ArrayList<Point> points = curve.getPoints();

                if (points.size() < 2){
                    Point p1 = points.get(0);
                    Point p2 = points.get(0);
                    g2d.strokeLine(p1.x, p1.y, p2.x, p2.y);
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
            }
            else if (shape instanceof Brush){
                Brush brush = (Brush)shape;
                ArrayList<Point> points = brush.getPoints();
                for (Point p : points) {
                    g2d.fillOval(p.x-2*shape.getThickness(), p.y-2*shape.getThickness(),
                            4*shape.getThickness(), 4*shape.getThickness());
                }
            }
            else if(shape instanceof Eraser){
                Eraser eraser = (Eraser)shape;
                ArrayList<Point> points = eraser.getPoints();
                for (Point p : points) {
                    g2d.clearRect(p.x-2*shape.getThickness(), p.y-2*shape.getThickness(),
                            4*shape.getThickness(), 4*shape.getThickness());
                }
            }
        }

    }
}