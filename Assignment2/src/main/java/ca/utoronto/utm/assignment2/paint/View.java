package ca.utoronto.utm.assignment2.paint;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.scene.canvas.Canvas;
import java.io.File;
import java.util.ArrayList;
import java.util.Observable;
import java.util.Observer;

/**
 * The view of the application
 */
public class View extends Canvas implements EventHandler<ActionEvent>, Observer {


        private PaintModel paintModel;
        private PaintPanel paintPanel;
        private ShapeChooserPanel shapeChooserPanel;
        private OutlineChooserPanel outlineChooserPanel;
        private ColorChoosePanel colorChosePanel;
        private ThicknessChooserPanel thicknessChooserPanel;
        private LayerManagerPanel layerManagerPanel;

    /**
     * Construct a new View
     * @param model
     * @param stage
     */
    public View(PaintModel model, Stage stage) {
            this.paintModel = model;
            this.paintPanel = new PaintPanel(this.paintModel);
            this.shapeChooserPanel = new ShapeChooserPanel(this);
            this.outlineChooserPanel = new OutlineChooserPanel(this);
            this.colorChosePanel = new ColorChoosePanel(this.paintPanel);
            this.thicknessChooserPanel = new ThicknessChooserPanel(this);
            this.layerManagerPanel = new LayerManagerPanel(model);
            ShapeDrawingCommand.setModel(model);

            BorderPane root = new BorderPane();
            HBox hbox = new HBox();
            hbox.getChildren().addAll(shapeChooserPanel, outlineChooserPanel, thicknessChooserPanel);
            root.setTop(createMenuBar());
            root.setCenter(this.paintPanel);
            root.setLeft(hbox);
            root.setBottom(colorChosePanel);
            root.setRight(layerManagerPanel);
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.setTitle("Paint");
            stage.show();
        }

    /**
     *
     * @return the related PaintModel
     */
    public PaintModel getPaintModel() {
        return this.paintModel;
    }

    // ugly way to do this?
        /*
        public void setMode(String mode){
            this.paintPanel.setMode(mode);
        }

         */

    /**
     *
     * @return the related PaintPanel
     */
    public PaintPanel getPaintPanel() {
        return this.paintPanel;
    }

    /**
     *
     * @return the menubar
     */
    private MenuBar createMenuBar() {

        MenuBar menuBar = new MenuBar();
        Menu menu;
        MenuItem menuItem;

        // A menu for File

        menu = new Menu("File");

        menuItem = new MenuItem("New");
        menuItem.setOnAction(this);
        menu.getItems().add(menuItem);

        menuItem = new MenuItem("Open");
        menuItem.setOnAction(this);
        menu.getItems().add(menuItem);

        menuItem = new MenuItem("Save");
        menuItem.setOnAction(this);
        menu.getItems().add(menuItem);

        menu.getItems().add(new SeparatorMenuItem());

        menuItem = new MenuItem("Exit");
        menuItem.setOnAction(this);
        menu.getItems().add(menuItem);

        menuBar.getMenus().add(menu);

        // Another menu for Edit

        menu = new Menu("Edit");

        menuItem = new MenuItem("Cut");
        menuItem.setOnAction(this);
        menu.getItems().add(menuItem);

        menuItem = new MenuItem("Copy");
        menuItem.setOnAction(this);
        menu.getItems().add(menuItem);

        menuItem = new MenuItem("Paste");
        menuItem.setOnAction(this);
        menu.getItems().add(menuItem);

        menu.getItems().add(new SeparatorMenuItem());
        menuItem = new MenuItem("Undo");
        menuItem.setOnAction(this);
        menu.getItems().add(menuItem);

        menuItem = new MenuItem("Redo");
        menuItem.setOnAction(this);
        menu.getItems().add(menuItem);

        menuBar.getMenus().add(menu);

        return menuBar;
    }


    /**
     * handle the mouse clicks on the menubar
     * @param event
     */
    @Override
        public void handle(ActionEvent event) {
                System.out.println(((MenuItem) event.getSource()).getText());
                String command = ((MenuItem) event.getSource()).getText();
                System.out.println(command);
                
                if (command.equals("Exit")) {
                        Platform.exit();
                } else if (command.equals("New")) {
                    Command newCommand = new NewCommand(paintModel);
                    newCommand.execute();
                } else if (command.equals("Save")) {
                    FileChooser fileChooser = new FileChooser();
                    fileChooser.setTitle("Save");
                    fileChooser.getExtensionFilters().add(
                        new FileChooser.ExtensionFilter("Text Files", "*.txt")
                    );
                    File file = fileChooser.showSaveDialog(null);
                    if (file != null) {
                        Command saveCommand = new SaveCommand(paintModel, file);
                        saveCommand.execute();
                    }
                } else if (command.equals("Open")) {
                    FileChooser fileChooser = new FileChooser();
                    fileChooser.setTitle("Open");
                    fileChooser.getExtensionFilters().add(
                        new FileChooser.ExtensionFilter("Text Files", "*.txt")
                    );
                    File file = fileChooser.showOpenDialog(null);
                    if (file != null) {
                        Command openCommand = new OpenCommand(paintModel, file);
                        openCommand.execute();
                        paintModel.update();
                    }
                }else if (command.equals("Undo")) {
                    paintModel.undo();
                }
        }
    public void update(Observable o, Object arg) {

        GraphicsContext g2d = this.getGraphicsContext2D();
        g2d.clearRect(0, 0, this.getWidth(), this.getHeight());
        ArrayList<Shape> shapes = this.paintModel.getShapes();
        for (Shape shape : shapes){
            g2d.setFill(shape.getColor());
            g2d.setStroke(shape.getColor());
            if (shape instanceof Circle) {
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
            else if(shape instanceof Squiggle){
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
            else if(shape instanceof Polyline){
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
            else if(shape instanceof Curve){
                Curve curve = (Curve)shape;
                ArrayList<Point> points = curve.getPoints();

                if (points.size() <= 2){
                    Point p1 = points.get(0);
                    Point p2 = points.get(1);
                    g2d.strokeLine(p1.x, p1.y, p2.x, p2.y);
                }

                if (points.size() > 2) {
                    Point startPoint = points.get(1);
                    Point controlPoint = points.get(2);
                    Point endPoint = points.get(3);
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
        }

    }

}
