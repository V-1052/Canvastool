package ca.utoronto.utm.assignment2.paint;

/**
 * Point is the basic element of the entire canvas.
 */
public class Point {
        double x, y; // Available to our package

        /**
         * Construct a new point object with its coordinate
         * @param x
         * @param y
         */
        Point(double x, double y){
                this.x=x; this.y=y;
        }
}
