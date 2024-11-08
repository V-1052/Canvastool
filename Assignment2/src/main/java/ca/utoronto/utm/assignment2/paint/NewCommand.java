package ca.utoronto.utm.assignment2.paint;

import javafx.stage.Stage;

public class NewCommand implements Command {
    private PaintModel paintModel;

    public NewCommand(PaintModel paintModel) {
        this.paintModel = paintModel;
    }

    @Override
    public void execute() {
        Stage newStage = new Stage();
        new View(new PaintModel(), newStage);
    }
}
