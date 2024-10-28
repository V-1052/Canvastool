package ca.utoronto.utm.assignment2.paint;
import javafx.scene.canvas.Canvas;
import javafx.event.EventHandler;
import javafx.event.EventType;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

import java.lang.foreign.MemorySegment;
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
                    this.model.addCircle(this.circle);

                } else if (mouseEventType.equals(MouseEvent.MOUSE_DRAGGED)) {
                    this.model.removeLastCircle();
                    double radius = Math.sqrt((this.circle.getCentre().x - mouseEvent.getX()) *
                            (this.circle.getCentre().x - mouseEvent.getX()) +
                            (this.circle.getCentre().y - mouseEvent.getY()) *
                                    (this.circle.getCentre().y - mouseEvent.getY()));
                    this.circle.setRadius(radius);
                    this.model.addCircle(this.circle);

                } else if (mouseEventType.equals(MouseEvent.MOUSE_MOVED)) {

                } else if (mouseEventType.equals(MouseEvent.MOUSE_RELEASED)) {
                    if (this.circle != null) {
                        //this.model.removeLastCircle();
                        //double radius = Math.sqrt((this.circle.getCentre().x-mouseEvent.getX()) *
                        //        (this.circle.getCentre().x-mouseEvent.getX()) +
                        //        (this.circle.getCentre().y-mouseEvent.getY()) *
                        //                (this.circle.getCentre().y-mouseEvent.getY()));
                        //this.circle.setRadius(radius);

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
                    this.model.addRectangle(this.rectangle);

                } else if (mouseEventType.equals(MouseEvent.MOUSE_DRAGGED)) {
                    this.model.removeLastRectangles();
                    this.rectangle.SetEndPoint(new Point(mouseEvent.getX(), mouseEvent.getY()));
                    this.model.addRectangle(this.rectangle);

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
                    this.model.addSquare(this.square);

                } else if (mouseEventType.equals(MouseEvent.MOUSE_DRAGGED)) {
                    this.model.removeLastSquare();
                    this.square.setEnd(new Point(mouseEvent.getX(),
                            mouseEvent.getY()));
                    this.model.addSquare(this.square);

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
                    this.model.addOval(oval);
                } else if (mouseEventType.equals(MouseEvent.MOUSE_DRAGGED)) {
                    Oval oval = this.model.getLastOval();
                    this.model.removeLastOval();
                    oval.setEnd(new Point(mouseEvent.getX(), mouseEvent.getY()));
                    this.model.addOval(oval);
                } else if (mouseEventType.equals(MouseEvent.MOUSE_RELEASED)) {
                    System.out.println("Added Oval");
                }
                break;
            case "Triangle":
                if (mouseEventType.equals(MouseEvent.MOUSE_PRESSED) && !drawline) {
                    System.out.println("Started Triangle");
                    Point start = new Point(mouseEvent.getX(), mouseEvent.getY());
                    this.triangle = new Triangle(start);
                    this.model.addTriangle(this.triangle);
                } else if (mouseEventType.equals(MouseEvent.MOUSE_DRAGGED) && !drawline) {
                    isdragging = true;
                    this.triangle.SetbaseEnd(new Point(mouseEvent.getX(), mouseEvent.getY()));
                    this.triangle.SetBaseline(Math.hypot(this.triangle.getBaseEnd().x - this.triangle.getBaseStart().x, this.triangle.getBaseEnd().y - this.triangle.getBaseStart().y));
                    this.model.addTriangle(this.triangle);
                } else if (mouseEventType.equals(MouseEvent.MOUSE_RELEASED) && !triangle.getBaseDraw()) {
                    isdragging = false;
                    this.triangle.lineDrawn();
                    drawline = true;
                } else if (mouseEventType.equals(MouseEvent.MOUSE_DRAGGED) && triangle.getBaseDraw()) {
                    isdragging = true;
                    this.model.removeLastTriangles();
                    this.triangle.SetThirdPoint(new Point(mouseEvent.getX(), mouseEvent.getY()));
                    this.triangle.SetSecond(Math.hypot(this.triangle.getThirdPoint().x - this.triangle.getBaseEnd().x, this.triangle.getThirdPoint().y - this.triangle.getBaseEnd().y));
                    this.triangle.SetThird(Math.hypot(this.triangle.getThirdPoint().x - this.triangle.getBaseStart().x, this.triangle.getThirdPoint().y - this.triangle.getBaseStart().y));
                    this.model.addTriangle(this.triangle);
                } else if (mouseEventType.equals(MouseEvent.MOUSE_RELEASED) && triangle.getBaseDraw()) {
                    drawline = false;
                    isdragging = false;
                    System.out.println("Added Triangle");
                    this.triangle = null;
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

        // Draw Circles
        ArrayList<Circle> circles = this.model.getCircles();

        g2d.setFill(Color.GREEN);
        for (Circle c : this.model.getCircles()) {
            double x = c.getCentre().x;
            double y = c.getCentre().y;
            double radius = c.getRadius();
            g2d.fillOval(x - radius, y - radius, radius * 2, radius * 2);
        }
        // Draw Rectangles
        ArrayList<Rectangle> rectangles = this.model.getRectangles();

        g2d.setFill(Color.BLUEVIOLET);
        for (Rectangle r : this.model.getRectangles()) {
            double x = Math.min(r.GetStartPiont().x, r.GetEndPiont().x);
            double y = Math.min(r.GetStartPiont().y, r.GetEndPiont().y);
            double w = r.GetWidth();
            double h = r.GetHeight();
            g2d.fillRect(x, y, w, h);
        }

        g2d.setFill(Color.PALEGOLDENROD);
        for (Square s : this.model.getSquares()) {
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

        // Draw Ovals
        g2d.setFill(Color.BLACK);
        for (Oval oval : this.model.getOvals()) {
            double x = Math.min(oval.getStart().x, oval.getEnd().x);
            double y = Math.min(oval.getStart().y, oval.getEnd().y);
            double w = Math.abs(oval.getStart().x - oval.getEnd().x);
            double h = Math.abs(oval.getStart().y - oval.getEnd().y);
            g2d.fillOval(x, y, w, h);
        }

        // Draw Triangles
        g2d.setFill(Color.RED);
        for (Triangle triangle : this.model.getTriangles()) {
            if (triangle.getBaseDraw()) {
                double x1 = triangle.getBaseStart().x;
                double y1 = triangle.getBaseStart().y;
                double x2 = triangle.getBaseEnd().x;
                double y2 = triangle.getBaseEnd().y;
                double x3 = triangle.getThirdPoint().x;
                double y3 = triangle.getThirdPoint().y;

                g2d.fillPolygon(new double[]{x1, x2, x3}, new double[]{y1, y2, y3}, 3);
            } else if(isdragging) {
                double x1 = triangle.getBaseStart().x;
                double y1 = triangle.getBaseStart().y;
                double x2 = triangle.getBaseEnd().x;
                double y2 = triangle.getBaseEnd().y;

                g2d.strokeLine(x1, y1, x2, y2);
            }
        }
    }
}