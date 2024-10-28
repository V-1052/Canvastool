package ca.utoronto.utm.assignment2.paint;

import java.util.ArrayList;
import java.util.Observable;

public class PaintModel extends Observable {
        private ArrayList<Point> points=new ArrayList<Point>();
        private ArrayList<Circle> circles=new ArrayList<Circle>();
        private ArrayList<Rectangle> rectangles=new ArrayList<Rectangle>();
        private ArrayList<Oval> ovals=new ArrayList<Oval>();
        private ArrayList<Triangle> triangles=new ArrayList<>();
        private ArrayList<Square> squares=new ArrayList<>();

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
        public void addSquare(Square s){
                this.squares.add(s);
                this.setChanged();
                this.notifyObservers();
        }
        public void addOval(Oval o) {
                this.ovals.add(o);
                this.setChanged();
                this.notifyObservers();
        }
        public void addTriangle(Triangle t){
                this.triangles.add(t);
                this.setChanged();
                this.notifyObservers();
        }
        public void addTriangle(){
//                this.triangles.add(t);
                this.setChanged();
                this.notifyObservers();
        }
        public ArrayList<Circle> getCircles(){
                return circles;
        }
        public ArrayList<Rectangle> getRectangles(){
                return rectangles;
        }
        public ArrayList<Square> getSquares(){
                return squares;
        }
        public ArrayList<Oval> getOvals(){return ovals;}
        public ArrayList<Triangle> getTriangles(){return triangles;}
        public Circle getLastCircle(){
                return circles.getLast();
        }
        public Oval getLastOval() {return ovals.getLast();}
        public Rectangle getLastRectangle(){return rectangles.get(rectangles.size()-1);}
        public Triangle getLastTriangle(){return triangles.get(triangles.size()-1);}
        public void removeLastCircle(){
                circles.remove(circles.size()-1);
        }
        public void removeLastRectangles(){
                rectangles.remove(rectangles.size()-1);
        }
        public void removeLastOval(){ovals.remove(ovals.size()-1);}
        public void removeLastSquare(){squares.remove(squares.size()-1);}
        public void removeLastTriangles(){
                if(triangles.size()>0) {triangles.remove(triangles.size()-1);}
        }
        public Triangle getLastTriangles(){
                if(triangles.size()>0) {return null;}
                return triangles.get(triangles.size()-1);
        }

}
