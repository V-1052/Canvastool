package ca.utoronto.utm.assignment2.paint;

import javafx.stage.Stage;

public class NewCommand implements Command {
    private PaintModel paintModel;

    public NewCommand(PaintModel paintModel) {
        this.paintModel = paintModel;
    }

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
