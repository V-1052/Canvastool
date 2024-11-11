package ca.utoronto.utm.assignment2.paint;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;

/**
 * ThicknessChooserPanel allows the user to choose the thickness of the line and brush/eraser
 */
public class ThicknessChooserPanel extends GridPane implements EventHandler<ActionEvent> {
    private View view;
    private Button selectedButton;

    /**
     * Construct a new ThicknessChooserPanel object
     * @param view
     */
    public ThicknessChooserPanel(View view) {
        this.view = view;

        String[] buttonLabels = {"1", "2", "3", "4", "5", "6", "7", "8", "9"};

        int row = 0;
        for (String label : buttonLabels) {
            Button button = new Button();
            Image icon;
            ImageView iconView;

            switch (label) {
                case "1":
                    button.setText("1");
                    button.setMinWidth(15);
                    button.setMinHeight(15);
                    this.selectedButton = button;
                    break;

                case "2":
                    button.setText("2");
                    button.setMinWidth(15);
                    button.setMinHeight(15);
                    break;

                case "3":
                    button.setText("3");
                    button.setMinWidth(15);
                    button.setMinHeight(15);
                    break;

                case "4":
                    button.setText("4");
                    button.setMinWidth(15);
                    button.setMinHeight(15);
                    break;

                case "5":
                    button.setText("5");
                    button.setMinWidth(15);
                    button.setMinHeight(15);
                    break;

                case "6":
                    button.setText("6");
                    button.setMinWidth(15);
                    button.setMinHeight(15);
                    break;

                case "7":
                    button.setText("7");
                    button.setMinWidth(15);
                    button.setMinHeight(15);
                    break;

                case "8":
                    button.setText("8");
                    button.setMinWidth(15);
                    button.setMinHeight(15);
                    break;

                case "9":
                    button.setText("9");
                    button.setMinWidth(15);
                    button.setMinHeight(15);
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
     * handle mouse clicks on the buttons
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
        int size = Integer.parseInt(command);
        view.getPaintModel().setSize(size);
    }
}
