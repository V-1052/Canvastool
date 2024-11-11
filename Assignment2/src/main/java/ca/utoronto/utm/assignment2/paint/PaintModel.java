package ca.utoronto.utm.assignment2.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

import java.util.*;

public class PaintModel extends Observable {
        private ArrayList<Point> points=new ArrayList<Point>();
        private ArrayList<Shape> shapes=new ArrayList<Shape>();
        private ArrayList<Layer> layers=
                new ArrayList<Layer>(Arrays.asList(new Layer("new layer 1")));

        private int currentLayer=0;
        private Color color = Color.BLACK;
        private boolean outline = false;
        private int size = 1;
        private GraphicsContext g2d;

        public void addG2d(GraphicsContext g2d) {
                this.g2d = g2d;
        }

        public void addShape(Shape shape){
                layers.get(getCurrentLayer()).addCommand(new ShapeDrawingCommand(shape));
                this.setChanged();
                this.notifyObservers();
        }

        public ArrayList<Shape> getShapes(){
                return shapes;
        }

        public Shape getLastShape(){
                if(currentLayer != -1) {return getLayers().get(getCurrentLayer()).getLastShape();}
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

        public void setSize(int size){
                this.size=size;
        }
        public int getSize(){
                return size;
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
        public void undo(){
                if (onVaildLayer()){
                        layers.get(currentLayer).undo();
                        update();
                }
                else {
                        System.out.println("Layer not valid");
                }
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
        public void deleteLayer(){
                layers.remove(currentLayer);
        }
        public boolean onVaildLayer(){
                return currentLayer >= 0;
        }
}
