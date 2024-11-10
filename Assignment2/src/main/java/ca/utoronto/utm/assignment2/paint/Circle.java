package ca.utoronto.utm.assignment2.paint;


public class Circle extends Shape{

        private double radius;
        private String type = "Circle";
        public Circle(Point centre, int radius){
                super(centre);
                this.radius = radius;
        }

        public void setCentre(Point centre) {
                this.points.set(0,centre);
        }

        public double getRadius() {
                return radius;
        }

        public void setRadius(double radius) {
                this.radius = radius;
                update();
        }

}
