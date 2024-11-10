package ca.utoronto.utm.assignment2.paint;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;

/**
 * OutlineChooserPanel allows the user to switch between drawing outline of the shape of fill it
 */
public class OutlineChooserPanel extends GridPane implements EventHandler<ActionEvent> {
    private View view;
    private Button selectedButton;

    /**
     * Construct a new OutlineChooserPanel
     * @param view
     */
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
                    this.selectedButton = button;
                    break;
            }
            this.add(button, 0, row);
            row++;
            button.setOnAction(this);
            button.setUserData(label);
        }

        if (selectedButton != null) {
            selectedButton.setStyle("");
        }
        selectedButton.setStyle("-fx-border-color: transparent; -fx-focus-color: transparent;  -fx-border-color: darkblue; -fx-border-width: 2; -fx-border-radius: 5;");

    }

    /**
     * Set the mode based on the user's choice
     * @param event
     */
    @Override
    public void handle(ActionEvent event) {
        if (selectedButton != null) {
            selectedButton.setStyle("");
        }
        selectedButton = (Button) event.getSource();
        selectedButton.setStyle("-fx-border-color: transparent; -fx-focus-color: " +
                "transparent;  -fx-border-color: darkblue; -fx-border-width: 2; " +
                "-fx-border-radius: 5;");

        String command = (String) ((Button) event.getSource()).getUserData();
        if (command.equals("Outline")) {
            view.getPaintModel().setOutline(true);
        } else if (command.equals("Fill")) {
            view.getPaintModel().setOutline(false);
        }
    }
}
