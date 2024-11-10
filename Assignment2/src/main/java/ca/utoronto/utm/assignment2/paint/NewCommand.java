package ca.utoronto.utm.assignment2.paint;

import javafx.stage.Stage;

/**
 * The NewCommand class is responsible for creating a new canvas with a new PaintModel.
 */

public class NewCommand implements Command {
    private PaintModel paintModel;
    /**
     * Creates a NewCommand with the specified PaintModel.
     *
     * @param paintModel The PaintModel to base the new canvas on.
     */
    public NewCommand(PaintModel paintModel) {
        this.paintModel = paintModel;
    }

    /**
     * Executes the NewCommand by creating a new PaintModel and opening it in a new canvas.
     */
    @Override
    public void execute() {
        PaintModel newModel = new PaintModel();
        Stage newStage = new Stage();
        View view = new View(newModel, newStage);
        
        view.getPaintPanel().setModel(newModel);
        
        newStage.setTitle("Paint");
        newStage.show();
        
    }
}
