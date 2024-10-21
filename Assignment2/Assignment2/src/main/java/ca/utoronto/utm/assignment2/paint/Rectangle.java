package ca.utoronto.utm.assignment2.paint;

public class Rectangle {
    private Point startpoint;
    private Point endpoint;
    private double width;
    private double height;

    public Rectangle(Point startpoint, Point endpoint, int width, int height) {
        this.startpoint = startpoint;
        this.endpoint = endpoint;
        this.width = width;
        this.height = height;
    }

    public Point GetStartPiont(){return startpoint;}
    public void SetStartPoint(Point startpoint){this.startpoint = startpoint;}
    public Point GetEndPiont(){return endpoint;}
    public void SetEndPoint(Point endpoint){this.endpoint = endpoint;}
    public double GetWidth(){return width;}
    public void SetWidth(double width){this.width = width;}
    public double GetHeight(){return height;}
    public void SetHeight(double height){this.height = height;}
}
