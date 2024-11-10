package ca.utoronto.utm.assignment2.paint;

/**
 * DrawingStrategyFactory aims to allocate the correct mode to the canvas.
 */
public class DrawingStrategyFactory {

    /**
     * the output is a new drawing strategy instance
     * @param mode
     * @return the required drawing strategy
     */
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
