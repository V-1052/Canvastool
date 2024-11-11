package ca.utoronto.utm.assignment2.paint;

/**
 * Circle is a shape that allows user to construct a new circle on the canvas.
 * @author songboy3
 *
 */
public class Circle extends Shape{

        private double radius;

        /**
         * Construct a new instance of brush
         * @param centre the center of the circle
         * @param radius the radius of the circle
         */
        public Circle(Point centre, int radius){
                super(centre);
                this.radius = radius;
                this.setType("Circle");
        }

        /**
         * set the center of the circle
         * @param centre the center
         */
        public void setCentre(Point centre) {
                this.points.set(0,centre);
        }

        /**
         *
         * @return the radius of the circle
         */
        public double getRadius() {
                return radius;
        }

        /**
         * Set the radius of the circle
         * @param radius radius
         */
        public void setRadius(double radius) {
                this.radius = radius;
                update();
        }

}
