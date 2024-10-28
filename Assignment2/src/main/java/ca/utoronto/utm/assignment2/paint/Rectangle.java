package ca.utoronto.utm.assignment2.paint;

public class Rectangle {
    private Point startpoint;
    private Point endpoint;
    private double width;
    private double height;
<<<<<<< HEAD
//test123456
    public Rectangle(Point startpoint, Point endpoint, int width, int height) {
=======

    public Rectangle(Point startpoint, Point endpoint, double width, double height) {
>>>>>>> US2.231
        this.startpoint = startpoint;
        this.endpoint = endpoint;
        this.width = width;
        this.height = height;
    }

    public Rectangle(Point startpoint) {
        this.startpoint = startpoint;
        this.endpoint = new Point(0,0);
        this.width = 0;
        this.height = 0;
    }

    public Point GetStartPiont(){return startpoint;}
    public void SetStartPoint(Point startpoint){this.startpoint = startpoint;}
    public Point GetEndPiont(){return endpoint;}

    public void SetEndPoint(Point endpoint){
        this.endpoint = endpoint;
        this.width = Math.abs(startpoint.x - endpoint.x);
        this.height = Math.abs(startpoint.y - endpoint.y);
    }
    public double GetWidth(){return width;}
//    public void SetWidth(double width){this.width = width;}
    public double GetHeight(){return height;}
//    public void SetHeight(double height){this.height = height;}
}
