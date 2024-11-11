package ca.utoronto.utm.assignment2.paint;
import javafx.scene.canvas.Canvas;
import javafx.event.EventHandler;
import javafx.event.EventType;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;

import java.awt.*;
import java.awt.image.BufferedImage;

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
            ArrayList<Layer> layers = this.model.getLayers();
            for (Layer layer : layers) {
                layer.execute();
            }

        }
    }
