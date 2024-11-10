package ca.utoronto.utm.assignment2.paint;

public class DrawingStrategyFactory {
    public static DrawingStrategy getStrategy(String mode) {
        switch (mode) {
            case "Circle":
                return new CircleDrawingStrategy();
            case "Rectangle":
                return new RectangleDrawingStrategy();
            case "Square":
                return new SquareDrawingStrategy();
            case "Squiggle":
                return new SquiggleDrawingStrategy();
            case "Oval":
                return new OvalDrawingStrategy();
            case "Triangle":
                return new TriangleDrawingStrategy();
            case "Polyline":
                return new PolylineDrawingStrategy();
            case "Curve":
                return new CurveDrawingStrategy();
            case "Brush":
                return new BrushDrawingStrategy();
            case "Eraser":
                return new EraserDrawingStrategy();

            default:
                throw new IllegalArgumentException("Unknown drawing mode: " + mode);
        }
    }
}
