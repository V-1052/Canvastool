package ca.utoronto.utm.assignment2.paint;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;

public class OutlineChooserPanel extends GridPane implements EventHandler<ActionEvent> {
    private View view;

    public OutlineChooserPanel(View view) {
        this.view = view;

        String[] buttonLabels = {"Outline", "Fill"};

        int row = 0;
        for (String label : buttonLabels) {
            Button button = new Button();
            Image icon;
            ImageView iconView;

            switch (label) {
                case "Outline":
                    icon = new Image("file:src/main/java/ca/utoronto/utm/assignment2/paint/images/circle.jpg");
                    iconView = new ImageView(icon);
                    iconView.setFitHeight(25);
                    iconView.setFitWidth(25);
                    button.setMinWidth(25);
                    button.setMinHeight(25);
                    button.setGraphic(iconView);
                    break;

                case "Fill":
                    icon = new Image("file:src/main/java/ca/utoronto/utm/assignment2/paint/images/filled_circle.jpg");
                    iconView = new ImageView(icon);
                    iconView.setFitHeight(25);
                    iconView.setFitWidth(25);
                    button.setMinWidth(25);
                    button.setMinHeight(25);
                    button.setGraphic(iconView);
                    break;
            }

            this.add(button, 0, row);
            row++;
            button.setOnAction(this);
            button.setUserData(label);
        }
    }

    @Override
    public void handle(ActionEvent event) {
        String command = (String) ((Button) event.getSource()).getUserData();
        if (command.equals("Outline")) {
            view.getPaintPanel().setOutline(true);
        } else if (command.equals("Fill")) {
            view.getPaintPanel().setOutline(false);
        }
    }
}
