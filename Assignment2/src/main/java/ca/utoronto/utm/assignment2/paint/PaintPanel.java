package ca.utoronto.utm.assignment2.paint;
import javafx.scene.canvas.Canvas;
import javafx.event.EventHandler;
import javafx.event.EventType;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

import java.util.ArrayList;
import java.util.Observable;
import java.util.Observer;

public class PaintPanel extends Canvas implements EventHandler<MouseEvent>, Observer {
    private String mode = "Circle";
    private PaintModel model;
    private boolean drawline = false;
    private boolean isdragging = false;

    public Circle circle; // This is VERY UGLY, should somehow fix this!!
    public Rectangle rectangle;
    public Triangle triangle;
    public Square square;

    public PaintPanel(PaintModel model) {
        super(300, 300);
        this.model = model;
        this.model.addObserver(this);

        this.addEventHandler(MouseEvent.MOUSE_PRESSED, this);
        this.addEventHandler(MouseEvent.MOUSE_RELEASED, this);
        this.addEventHandler(MouseEvent.MOUSE_MOVED, this);
        this.addEventHandler(MouseEvent.MOUSE_CLICKED, this);
        this.addEventHandler(MouseEvent.MOUSE_DRAGGED, this);
    }

    /**
     * Controller aspect of this
     */
    public void setMode(String mode) {
        this.mode = mode;
        System.out.println(this.mode);
    }

    @Override
    public void handle(MouseEvent mouseEvent) {
        // Later when we learn about inner classes...
        // https://docs.oracle.com/javafx/2/events/DraggablePanelsExample.java.htm

        EventType<MouseEvent> mouseEventType = (EventType<MouseEvent>) mouseEvent.getEventType();

        // "Circle", "Rectangle", "Square", "Squiggle", "Polyline"
        switch (this.mode) {
            case "Circle":
                if (mouseEventType.equals(MouseEvent.MOUSE_PRESSED)) {
                    System.out.println("Started Circle");
                    Point centre = new Point(mouseEvent.getX(), mouseEvent.getY());
                    this.circle = new Circle(centre, 0);
                    this.model.addShape(this.circle);

                } else if (mouseEventType.equals(MouseEvent.MOUSE_DRAGGED)) {
                    this.model.removeLastCircle();
                    double radius = Math.sqrt((this.circle.getStart().x - mouseEvent.getX()) *
                            (this.circle.getStart().x - mouseEvent.getX()) +
                            (this.circle.getStart().y - mouseEvent.getY()) *
                                    (this.circle.getStart().y - mouseEvent.getY()));
                    this.circle.setRadius(radius);
                    this.model.addShape(this.circle);

                } else if (mouseEventType.equals(MouseEvent.MOUSE_MOVED)) {

                } else if (mouseEventType.equals(MouseEvent.MOUSE_RELEASED)) {
                    if (this.circle != null) {
                        System.out.println("Added Circle");
                        this.circle = null;
                    }
                }

                break;
            case "Rectangle":
                if (mouseEventType.equals(MouseEvent.MOUSE_PRESSED)) {
                    System.out.println("Started Rectangle");
                    Point start = new Point(mouseEvent.getX(), mouseEvent.getY());
                    this.rectangle = new Rectangle(start);
                    this.model.addShape(this.rectangle);

                } else if (mouseEventType.equals(MouseEvent.MOUSE_DRAGGED)) {
                    this.model.removeLastRectangles();
                    this.rectangle.setEnd(new Point(mouseEvent.getX(), mouseEvent.getY()));
                    this.model.addShape(this.rectangle);

                } else if (mouseEventType.equals(MouseEvent.MOUSE_MOVED)) {

                } else if (mouseEventType.equals(MouseEvent.MOUSE_RELEASED)) {
                    if (this.rectangle != null) {
                        System.out.println("Added Rectangle");
                        this.rectangle = null;
                    }
                }

                break;
            case "Square":
                if (mouseEventType.equals(MouseEvent.MOUSE_PRESSED)) {
                    System.out.println("Started Square");
                    Point start = new Point(mouseEvent.getX(), mouseEvent.getY());
                    this.square = new Square(start);
                    this.model.addShape(this.square);

                } else if (mouseEventType.equals(MouseEvent.MOUSE_DRAGGED)) {
                    this.model.removeLastSquare();
                    this.square.setEnd(new Point(mouseEvent.getX(),
                            mouseEvent.getY()));
                    this.model.addShape(this.square);

                } else if (mouseEventType.equals(MouseEvent.MOUSE_MOVED)) {

                } else if (mouseEventType.equals(MouseEvent.MOUSE_RELEASED)) {
                    if (this.square != null) {
                        System.out.println("Added Square");
                        this.square = null;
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
                    Oval oval = new Oval(new Point(mouseEvent.getX(), mouseEvent.getY()),
                            new Point(mouseEvent.getX(), mouseEvent.getY()));
                    this.model.addShape(oval);
                } else if (mouseEventType.equals(MouseEvent.MOUSE_DRAGGED)) {
                    Oval oval = this.model.getLastOval();
                    this.model.removeLastOval();
                    oval.setEnd(new Point(mouseEvent.getX(), mouseEvent.getY()));
                    this.model.addShape(oval);
                } else if (mouseEventType.equals(MouseEvent.MOUSE_RELEASED)) {
                    System.out.println("Added Oval");
                }
                break;
            case "Triangle":
                if (mouseEventType.equals(MouseEvent.MOUSE_PRESSED)) {

                    Point start = new Point(mouseEvent.getX(), mouseEvent.getY());
                    if (this.triangle == null || triangle.getNumPoints()==3) {
                        this.triangle = new Triangle(start);
                        System.out.println("Started Triangle");
                        model.addShape();
                      this.model.addShape();
                    }
                    else if(this.triangle.getNumPoints()==1){
                        this.triangle.addPoint(start);
                        this.model.addShape();
                    }
                    else {
                        this.triangle.addPoint(start);
                    }

                } else if (mouseEventType.equals(MouseEvent.MOUSE_DRAGGED)) {
                    Point start = new Point(mouseEvent.getX(), mouseEvent.getY());
                    if(this.triangle.getNumPoints()==1){
                        triangle.addPoint(start);
                    }
                    else {
                        triangle.removePoint();
                        triangle.addPoint(start);
                    }
                    model.hasChanged();
                    model.notifyObservers();
                  this.model.addShape();
                } else if (mouseEventType.equals(MouseEvent.MOUSE_RELEASED)) {
                    Point start = new Point(mouseEvent.getX(), mouseEvent.getY());
                    if (this.triangle.getNumPoints()==1) {
                        this.triangle = new Triangle(start);
                    }
                    else if(this.triangle.getNumPoints()==3){
                        this.model.addShape(this.triangle);
                        System.out.println("Added Triangle");
                    }
                    else {
                    }
                }
                break;
            default:
                break;
        }
    }

    public void update(Observable o, Object arg) {

        GraphicsContext g2d = this.getGraphicsContext2D();
        g2d.clearRect(0, 0, this.getWidth(), this.getHeight());
        // Draw Lines
        ArrayList<Point> points = this.model.getPoints();

        g2d.setFill(Color.RED);
        for (int i = 0; i < points.size() - 1; i++) {
            if (points.get(i).x != -1 && points.get(i).y != -1
                    && points.get(i + 1).x != -1 && points.get(i + 1).y != -1) {
                Point p1 = points.get(i);
                Point p2 = points.get(i + 1);
                g2d.strokeLine(p1.x, p1.y, p2.x, p2.y);
            }

        }
        ArrayList<Shape> shapes = this.model.getShapes();
        for (Shape shape : shapes){
            if (shape instanceof Circle) {
                g2d.setFill(Color.GREEN);
                double x = shape.getStart().x;
                double y = shape.getStart().y;
                double radius = ((Circle)shape).getRadius();
                g2d.fillOval(x - radius, y - radius, radius * 2, radius * 2);
            }
            else if(shape instanceof Rectangle){
                g2d.setFill(Color.BLUEVIOLET);
                Rectangle r = (Rectangle)shape;
                double x = Math.min(r.getStart().x, r.getEnd().x);
                double y = Math.min(r.getStart().y, r.getEnd().y);
                double w = r.GetWidth();
                double h = r.GetHeight();
                g2d.fillRect(x, y, w, h);
            }
            else if(shape instanceof Square){
                g2d.setFill(Color.PALEGOLDENROD);
                Square s = (Square)shape;
                double x = Math.min(s.getStart().x, s.getEnd().x);
                double y = Math.min(s.getStart().y, s.getEnd().y);
                double w = s.getWidth();
                double h = s.getHeight();
                double side = Math.abs(Math.max(Math.abs(w),Math.abs(h)));
                if (w>0 && h>0) {
                    g2d.fillRect(s.getStart().x,  s.getStart().y, side, side);
                }
                else if(w>0 && h<0){
                    g2d.fillRect(s.getStart().x,  s.getStart().y-side, side, side);
                }
                else if(w<0 && h>0){
                    g2d.fillRect(s.getStart().x-side,  s.getStart().y, side, side);
                }
                else {
                    g2d.fillRect(s.getStart().x-side,  s.getStart().y-side, side, side);
                }
            }
            else if(shape instanceof Oval){
                g2d.setFill(Color.BLACK);
                Oval oval = (Oval)shape;
                double x = Math.min(oval.getStart().x, oval.getEnd().x);
                double y = Math.min(oval.getStart().y, oval.getEnd().y);
                double w = Math.abs(oval.getStart().x - oval.getEnd().x);
                double h = Math.abs(oval.getStart().y - oval.getEnd().y);
                g2d.fillOval(x, y, w, h);
            }
            else if(shape instanceof Triangle){
                g2d.setFill(Color.RED);
                Triangle triangle = (Triangle)shape;
                if (triangle.getNumPoints()==2) {
                    ArrayList<Point> triangles = triangle.getPoints();
                    g2d.strokeLine(triangles.get(0).x, triangles.get(0).y,
                            triangles.get(1).x ,triangles.get(1).y);
                } else if(triangle.getNumPoints()==3) {
                    ArrayList<Point> triangles = triangle.getPoints();
                    g2d.fillPolygon(new double[]{triangles.get(0).x,
                                    triangles.get(1).x, triangles.get(2).x},
                            new double[]{triangles.get(0).y,
                                    triangles.get(1).y, triangles.get(2).y}, 3);
                }
            }

        }


        // Draw Triangles
        g2d.setFill(Color.RED);
        if (this.triangle != null){
            if (triangle.getNumPoints()==2) {
                ArrayList<Point> triangles = triangle.getPoints();
                g2d.strokeLine(triangles.get(0).x, triangles.get(0).y,
                        triangles.get(1).x ,triangles.get(1).y);
            } else if(triangle.getNumPoints()==3) {
                ArrayList<Point> triangles = triangle.getPoints();
                g2d.fillPolygon(new double[]{triangles.get(0).x,
                                triangles.get(1).x, triangles.get(2).x},
                        new double[]{triangles.get(0).y,
                                triangles.get(1).y, triangles.get(2).y}, 3);
            }
        }
        // Still Draw Triangles
    }
}