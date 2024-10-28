package ca.utoronto.utm.assignment2.paint;

import java.util.ArrayList;
import java.util.Observable;

public class PaintModel extends Observable {
        private ArrayList<Point> points=new ArrayList<Point>();
        private ArrayList<Circle> circles=new ArrayList<Circle>();
        private ArrayList<Rectangle> rectangles=new ArrayList<Rectangle>();
<<<<<<< HEAD
        private ArrayList<Oval> ovals=new ArrayList<Oval>();
=======
        private ArrayList<Triangle> triangles=new ArrayList<>();
>>>>>>> US2.231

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
<<<<<<< HEAD
        public void addOval(Oval o){
                this.ovals.add(o);
=======
        public void addTriangle(Triangle t){
                this.triangles.add(t);
>>>>>>> US2.231
                this.setChanged();
                this.notifyObservers();
        }
        public ArrayList<Circle> getCircles(){
                return circles;
        }
        public ArrayList<Rectangle> getRectangles(){
                return rectangles;
        }
<<<<<<< HEAD
        public ArrayList<Oval> getOvals(){return ovals;}
=======
        public ArrayList<Triangle> getTriangles(){return triangles;}
>>>>>>> US2.231
        public Circle getLastCircle(){
                return circles.getLast();
        }
<<<<<<< HEAD
        public Oval getLastOval() {return ovals.getLast();}
=======
        public Rectangle getLastRectangle(){return rectangles.get(rectangles.size()-1);}
        public Triangle getLastTriangle(){return triangles.get(triangles.size()-1);}
>>>>>>> US2.231
        public void removeLastCircle(){
                circles.remove(circles.size()-1);
        }
        public void removeLastRectangles(){
                rectangles.remove(rectangles.size()-1);
        }
<<<<<<< HEAD
        public void removeLastOvals(){ovals.remove(ovals.size()-1);
=======
        public void removeLastTriangles(){
                triangles.remove(triangles.size()-1);
>>>>>>> US2.231
        }
}
