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

/**
 * The canvas that contains most of the drawn shapes.
 */
public class PaintPanel extends Canvas implements EventHandler<MouseEvent>, Observer {
    private DrawingStrategy currentStrategy;
    private String mode = "Circle";
    private PaintModel model;
    private GraphicsContext g2d;


    /**
     * Constructs a new paint panel
     * @param model the model corresponding to the panel
     */
    public PaintPanel(PaintModel model) {
        super(300, 300);
        g2d = this.getGraphicsContext2D();
        this.model = model;
        this.model.addObserver(this);
        this.model.addG2d(g2d);
        this.currentStrategy = DrawingStrategyFactory.getStrategy(mode);


        this.addEventHandler(MouseEvent.MOUSE_PRESSED, this);
        this.addEventHandler(MouseEvent.MOUSE_RELEASED, this);
        this.addEventHandler(MouseEvent.MOUSE_MOVED, this);
        this.addEventHandler(MouseEvent.MOUSE_CLICKED, this);
        this.addEventHandler(MouseEvent.MOUSE_DRAGGED, this);
    }

    /**
     * Set the current drawing mode
     * @param model
     */
    public void setModel(PaintModel model) {
        this.model = model;
    }

    /**
     * Controller aspect of this
     */
    public void setMode(String mode) {
        this.mode = mode;
        this.currentStrategy = DrawingStrategyFactory.getStrategy(mode);
    }

    /**
     * Set the current color
     * @param color
     */
    public void setColor(Color color) {
        model.setColor(color);
    }

    /**
     * handles the mouse event based on the mode selected by the user
     * @param mouseEvent
     */
    @Override
    public void handle(MouseEvent mouseEvent) {
        EventType<MouseEvent> mouseEventType = (EventType<MouseEvent>) mouseEvent.getEventType();
        if (mouseEventType == MouseEvent.MOUSE_MOVED) {
            return;
        } else if (model.onVaildLayer()) {
            currentStrategy.handle(model, mouseEvent);
        } else {
            System.out.println("Not on a vaild layer");
        }
    }

    /**
     * Update the canvas
     * @param o     the observable object.
     * @param arg   an argument passed to the {@code notifyObservers}
     *                 method.
     */
    public void update(Observable o, Object arg) {
        g2d.clearRect(0, 0, this.getWidth(), this.getHeight());
        ArrayList<Shape> shapes = this.model.getShapes();

        //System.out.println(shapes.size());
        for (Shape shape : shapes) {
            g2d.setFill(shape.getColor());
            g2d.setStroke(shape.getColor());
            g2d.setLineWidth(shape.getThickness());
            if (shape instanceof Circle) {
                //System.out.println(shape.getColor().toString());
                //g2d.setFill(shape.getColor());
                double x = shape.getStart().x;
                double y = shape.getStart().y;
                double radius = ((Circle) shape).getRadius();
                if (shape.getOutline()) {
                    g2d.strokeOval(x - radius, y - radius, 2 * radius, 2 * radius);
                } else {
                    g2d.fillOval(x - radius, y - radius, radius * 2, radius * 2);
                }
            } else if (shape instanceof Rectangle) {
                //g2d.setFill(shape.getColor());
                Rectangle r = (Rectangle) shape;
                double x = Math.min(r.getStart().x, r.getEnd().x);
                double y = Math.min(r.getStart().y, r.getEnd().y);
                double w = r.GetWidth();
                double h = r.GetHeight();
                if (shape.getOutline()) {
                    g2d.strokeRect(x, y, w, h);
                } else {
                    g2d.fillRect(x, y, w, h);
                }
            } else if (shape instanceof Square) {
                //g2d.setFill(shape.getColor());
                Square s = (Square) shape;
                double x = Math.min(s.getStart().x, s.getEnd().x);
                double y = Math.min(s.getStart().y, s.getEnd().y);
                double w = s.getWidth();
                double h = s.getHeight();
                double side = Math.abs(Math.max(Math.abs(w), Math.abs(h)));
                if (w > 0 && h > 0 && shape.getOutline()) {
                    g2d.strokeRect(s.getStart().x, s.getStart().y, side, side);
                } else if (w > 0 && h > 0 && !shape.getOutline()) {
                    g2d.fillRect(s.getStart().x, s.getStart().y, side, side);
                } else if (w > 0 && h < 0 && shape.getOutline()) {
                    g2d.strokeRect(s.getStart().x, s.getStart().y - side, side, side);
                } else if (w > 0 && h < 0 && !shape.getOutline()) {
                    g2d.fillRect(s.getStart().x, s.getStart().y - side, side, side);
                } else if (w < 0 && h > 0 && shape.getOutline()) {
                    g2d.strokeRect(s.getStart().x - side, s.getStart().y, side, side);
                } else if (w < 0 && h > 0 && !shape.getOutline()) {
                    g2d.fillRect(s.getStart().x - side, s.getStart().y, side, side);
                } else if (w < 0 && h < 0 && shape.getOutline()) {
                    g2d.strokeRect(s.getStart().x - side, s.getStart().y - side, side, side);
                } else if (w < 0 && h < 0 && !shape.getOutline()) {
                    g2d.fillRect(s.getStart().x - side, s.getStart().y - side, side, side);
                }
            } else if (shape instanceof Oval) {
                //g2d.setFill(shape.getColor());
                Oval oval = (Oval) shape;
                double x = Math.min(oval.getStart().x, oval.getEnd().x);
                double y = Math.min(oval.getStart().y, oval.getEnd().y);
                double w = Math.abs(oval.getStart().x - oval.getEnd().x);
                double h = Math.abs(oval.getStart().y - oval.getEnd().y);
                if (shape.getOutline()) {
                    g2d.strokeOval(x, y, w, h);
                } else {
                    g2d.fillOval(x, y, w, h);
                }
            } else if (shape instanceof Triangle) {
                //g2d.setFill(shape.getColor());
                Triangle triangle = (Triangle) shape;
                if (triangle.getNumPoints() == 2) {
                    ArrayList<Point> triangles = triangle.getPoints();
                    g2d.strokeLine(triangles.get(0).x, triangles.get(0).y,
                            triangles.get(1).x, triangles.get(1).y);
                } else if (triangle.getNumPoints() == 3 && triangle.getOutline()) {
                    ArrayList<Point> triangles = triangle.getPoints();
                    g2d.strokePolygon(new double[]{triangles.get(0).x,
                                    triangles.get(1).x, triangles.get(2).x},
                            new double[]{triangles.get(0).y,
                                    triangles.get(1).y, triangles.get(2).y}, 3);
                } else {
                    ArrayList<Point> triangles = triangle.getPoints();
                    g2d.fillPolygon(new double[]{triangles.get(0).x,
                                    triangles.get(1).x, triangles.get(2).x},
                            new double[]{triangles.get(0).y,
                                    triangles.get(1).y, triangles.get(2).y}, 3);
                }
            } else if (shape instanceof Squiggle | shape instanceof Polyline) {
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
            else if (shape instanceof Curve) {//instanceof should be changed
                Curve curve = (Curve) shape;
                ArrayList<Point> points = curve.getPoints();

                if (points.size() < 2) {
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
            } else if (shape instanceof Brush) {
                Brush brush = (Brush) shape;
                ArrayList<Point> points = brush.getPoints();
                for (Point p : points) {
                    g2d.fillOval(p.x - 2 * shape.getThickness(), p.y - 2 * shape.getThickness(),
                            4 * shape.getThickness(), 4 * shape.getThickness());
                }
            } else if (shape instanceof Eraser) {
                Eraser eraser = (Eraser) shape;
                ArrayList<Point> points = eraser.getPoints();
                for (Point p : points) {
                    g2d.clearRect(p.x - 2 * shape.getThickness(), p.y - 2 * shape.getThickness(),
                            4 * shape.getThickness(), 4 * shape.getThickness());
                }
            }

            ArrayList<Layer> layers = this.model.getLayers();
            for (Layer layer : layers) {
                layer.execute();

            }

        }
    }
}