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
    private GraphicsContext g2d;

    public PaintPanel(PaintModel model) {
        super(300, 300);
        g2d = this.getGraphicsContext2D();
        this.model = model;
        Shape.model = model;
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
     * Controller aspect of this
     */
    public void setMode(String mode) {
        this.mode = mode;
        this.currentStrategy = DrawingStrategyFactory.getStrategy(mode);
    }

    public void setOutline(boolean outline) {
        model.setOutline(outline);
    }

    public void setColor(Color color) {
        model.setColor(color);
    }

    @Override
    public void handle(MouseEvent mouseEvent) {
        EventType<MouseEvent> mouseEventType = (EventType<MouseEvent>) mouseEvent.getEventType();
        if (mouseEventType == MouseEvent.MOUSE_MOVED) {
            return;
        }
        else if (model.onVaildLayer()){
            currentStrategy.handle(model, mouseEvent);
        }
        else {
            System.out.println("Not on a vaild layer");
        }
    }

    public void update(Observable o, Object arg) {
        g2d.clearRect(0, 0, this.getWidth(), this.getHeight());
        ArrayList<Layer> layers = this.model.getLayers();
        for (Layer layer : layers) {
            layer.execute();
        }

    }
}