package ca.utoronto.utm.assignment2.paint;

import ca.utoronto.utm.assignment2.paint.PaintModel;
import ca.utoronto.utm.assignment2.paint.Point;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class Triangle {
    private Point baseStart;
    private Point baseEnd;
    private Point thirdPoint;
    private boolean baseDrawn;
    private double baseline;
    private double third;
    private double second;

    public Triangle(Point baseStart, Point baseEnd, Point thirdPoint, double baseline, double third, double second) {
        this.baseStart = baseStart;
        this.baseEnd = baseEnd;
        this.thirdPoint = thirdPoint;
        this.baseline = baseline;
        this.third = third;
        this.second = second;
        this.baseDrawn = false;
    }

    public Triangle(Point baseStart) {
        this.baseStart = baseStart;
        this.baseEnd = new Point(0, 0);
        this.thirdPoint = new Point(0, 0);
        this.baseline = 0;
        this.third = 0;
        this.second = 0;
        this.baseDrawn = false;
    }


    public Point getBaseStart() {return baseStart;}

    public Point getBaseEnd() {return baseEnd;}

    public Point getThirdPoint() {return thirdPoint;}

    public boolean getBaseDraw() {return baseDrawn;}

    public void lineDrawn() {baseDrawn = true;}

    public void triangleDrawn() {baseDrawn = false;}

    public void SetbaseEnd(Point baseEnd) {this.baseEnd = baseEnd;}

    public void SetThirdPoint(Point thirdPoint) {this.thirdPoint = thirdPoint;}

    public void SetBaseline(double baseline) {this.baseline = baseline;}

    public void SetThird(double third) {this.third = third;}

    public void SetSecond(double second) {this.second = second;}
}



