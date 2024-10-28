package ca.utoronto.utm.assignment2.paint;

import java.util.ArrayList;
import java.util.Observable;

public class PaintModel extends Observable {
        private ArrayList<Point> points=new ArrayList<Point>();
        private ArrayList<Circle> circles=new ArrayList<Circle>();
        private ArrayList<Rectangle> rectangles=new ArrayList<Rectangle>();
        private ArrayList<Oval> ovals=new ArrayList<Oval>();

        public void addPoint(Point p){
                this.points.add(p);
                this.setChanged();
                this.notifyObservers();
        }
        public ArrayList<Point> getPoints(){
                return points;
        }

        public void addCircle(Circle c){
                this.circles.add(c);
                this.setChanged();
                this.notifyObservers();
        }
        public void addRectangle(Rectangle r){
                this.rectangles.add(r);
                this.setChanged();
                this.notifyObservers();
        }
        public void addOval(Oval o){
                this.ovals.add(o);
                this.setChanged();
                this.notifyObservers();
        }
        public ArrayList<Circle> getCircles(){
                return circles;
        }
        public ArrayList<Rectangle> getRectangles(){
                return rectangles;
        }
        public ArrayList<Oval> getOvals(){return ovals;}
        public Circle getLastCircle(){
                return circles.getLast();
        }
        public Oval getLastOval() {return ovals.getLast();}
        public void removeLastCircle(){
                circles.remove(circles.size()-1);
        }
        public void removeLastRectangles(){
                rectangles.remove(rectangles.size()-1);
        }
        public void removeLastOvals(){ovals.remove(ovals.size()-1);
        }
}
