package ca.utoronto.utm.assignment2.paint;

public class Oval {
    private Point start, end;
    public Oval(Point start, Point end) {
        this.start = start;
        this.end = end;
    }
    public Point getStart() {
        return start;
    }
    public Point getEnd() {
        return end;
    }
    public void setStart(Point start) {
        this.start = start;
    }
    public void setEnd(Point end) {
        this.end = end;
    }
}
