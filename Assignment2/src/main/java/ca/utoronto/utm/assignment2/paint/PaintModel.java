package ca.utoronto.utm.assignment2.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

import java.util.*;

public class PaintModel extends Observable {
        private ArrayList<Point> points=new ArrayList<Point>();
        private ArrayList<Shape> shapes=new ArrayList<Shape>();
        private ArrayList<Layer> layers=
                new ArrayList<Layer>(Arrays.asList(new Layer("new layer 1")));
        private int currentLayer=-1;
        private Color color = Color.BLACK;
        private boolean outline = false;
        private GraphicsContext g2d;
        public void addPoint(Point p){
                this.points.add(p);
                this.setChanged();
                this.notifyObservers();
        }
        public ArrayList<Point> getPoints(){
                return points;
        }

        public void addShape(Shape shape){
                layers.get(getCurrentLayer()).addCommand(new ShapeDrawingCommand(shape));
                this.shapes.add(shape);
                this.setChanged();
                this.notifyObservers();
        }

        public ArrayList<Shape> getShapes(){
                return shapes;
        }

        public Shape getLastShape(){
                if(shapes.size()>0) {return shapes.get(shapes.size()-1);}
                return null;
        }

        public void update(){
                setChanged();notifyObservers();
        }

        public void setColor(Color color){
                this.color=color;
        }
        public Color getColor(){
                return color;
        }
        public void removeLastShape(){
                if(!shapes.isEmpty()) {
                        shapes.removeLast();
                        this.setChanged();
                        this.notifyObservers();
                }
        }

        public void setOutline(boolean outline){
                this.outline=outline;
        }
        public boolean getOutline(){
                return outline;
        }
        public GraphicsContext getG2d(){
                return g2d;
        }
        public ArrayList<Layer> getLayers() {
                return layers;
        }
        public int getCurrentLayer(){
                return currentLayer;
        }
        public void setLayer(int layer){
                currentLayer=layer;
                this.setChanged();
                this.notifyObservers();
        }
        public void addLayer(Layer layer){
                layers.add(layer);
                this.setChanged();
                this.notifyObservers();
                System.out.println(layers.size());
        }
        public void changeLayer(int newLayer){
                currentLayer=newLayer;
        }
        public void moveLayerUp(){
                if (currentLayer == 0) {
                        System.out.println("The layer is already at the top and " +
                                "cannot be moved up");
                }
                else{
                        Collections.swap(layers, currentLayer, currentLayer - 1);
                        currentLayer--;
                        update();
                }
        }
        public void moveLayerDown(){
                if (currentLayer == layers.size() - 1) {
                        System.out.println("The layer is already at the buttom and" +
                                " " +
                                "cannot be moved down");
                }
                else{
                        Collections.swap(layers, currentLayer, currentLayer + 1);
                        currentLayer++;
                        update();
                }
        }
}
