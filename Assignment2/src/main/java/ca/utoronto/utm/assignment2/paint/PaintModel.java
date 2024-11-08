package ca.utoronto.utm.assignment2.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

import java.util.*;

public class PaintModel extends Observable {
        private ArrayList<Point> points=new ArrayList<Point>();
        private ArrayList<Shape> shapes=new ArrayList<Shape>();
        private ArrayList<Layer> layers=
                new ArrayList<Layer>(Arrays.asList(new Layer("a"),new Layer("b")));
        private Layer currentLayer;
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
                currentLayer.addCommand(new ShapeDrawingCommand(shape));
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
        public void changeLayer(Layer newLayer){
                currentLayer=newLayer;
        }
}
