package ca.utoronto.utm.assignment2.paint;

import javafx.scene.paint.Color;

import java.util.ArrayList;
import java.util.Observable;

public class PaintModel extends Observable {
        private ArrayList<Point> points=new ArrayList<Point>();
        private ArrayList<Shape> shapes=new ArrayList<Shape>();
        private Color color = Color.BLACK;
        private boolean outline = false;
        private int size = 1;

        public void addPoint(Point p){
                this.points.add(p);
                this.setChanged();
                this.notifyObservers();
        }
        public ArrayList<Point> getPoints(){
                return points;
        }

        public void addShape(Shape shape){
                this.shapes.add(shape);
                this.setChanged();
                this.notifyObservers();
        }

        public ArrayList<Shape> getShapes(){
                return shapes;
        }

        public Shape getLastShape(){
                if(shapes.size()>0) {return shapes.get(shapes.size()-1);}
//                System.out.println("no vaild shape in shapes");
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

}
