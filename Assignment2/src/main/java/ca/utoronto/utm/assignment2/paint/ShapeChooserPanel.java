package ca.utoronto.utm.assignment2.paint;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;

/**
 * ShapeChooserPanel allows the user to switch between the drawing mode of shapes
 */
public class ShapeChooserPanel extends GridPane implements EventHandler<ActionEvent> {

        private View view;
        private Button selectedButton;

        /**
         * Construct a new ShapeChooserPanel
         * @param view
         */
        public ShapeChooserPanel(View view) {
                this.view = view;

                String[] buttonLabels = { "Circle", "Rectangle", "Square", "Squiggle", "Polyline", "Oval", "Triangle","Curve", "Brush", "Eraser" };

                int row = 0;
                for (String label : buttonLabels) {
                        Button button = new Button();
                        Image icon;
                        ImageView iconView;
                        switch (label) {
                                case "Circle":
                                        icon = new Image("file:src/main/java/ca/utoronto/utm/assignment2/paint/images/circle.jpg");
                                        iconView = new ImageView(icon);
                                        iconView.setFitHeight(25);
                                        iconView.setFitWidth(25);
                                        button.setMinWidth(25);
                                        button.setMinHeight(25);
                                        button.setGraphic(iconView);
                                        this.selectedButton = button;
                                        break;
                                case "Rectangle":
                                        icon = new Image("file:src/main/java/ca/utoronto/utm/assignment2/paint/images/rectangle.jpg");
                                        iconView = new ImageView(icon);
                                        iconView.setFitHeight(25);
                                        iconView.setFitWidth(25);
                                        button.setMinWidth(25);
                                        button.setMinHeight(25);
                                        button.setGraphic(iconView);
                                        break;
                                case "Square":
                                        icon = new Image("file:src/main/java/ca/utoronto/utm/assignment2/paint/images/square.jpg");
                                        iconView = new ImageView(icon);
                                        iconView.setFitHeight(25);
                                        iconView.setFitWidth(25);
                                        button.setMinWidth(25);
                                        button.setMinHeight(25);
                                        button.setGraphic(iconView);
                                        break;
                                case "Squiggle":
                                        icon = new Image("file:src/main/java/ca/utoronto/utm/assignment2/paint/images/curved-line.jpg");
                                        iconView = new ImageView(icon);
                                        iconView.setFitHeight(25);
                                        iconView.setFitWidth(25);
                                        button.setMinWidth(25);
                                        button.setMinHeight(25);
                                        button.setGraphic(iconView);
                                        break;
                                case "Polyline":
                                        icon = new Image("file:src/main/java/ca/utoronto/utm/assignment2/paint/images/polyline.jpg");
                                        iconView = new ImageView(icon);
                                        iconView.setFitHeight(25);
                                        iconView.setFitWidth(25);
                                        button.setMinWidth(25);
                                        button.setMinHeight(25);
                                        button.setGraphic(iconView);
                                        break;
                                case "Oval":
                                        icon = new Image("file:src/main/java/ca/utoronto/utm/assignment2/paint/images/oval.jpg");
                                        iconView = new ImageView(icon);
                                        iconView.setFitHeight(25);
                                        iconView.setFitWidth(25);
                                        button.setMinWidth(25);
                                        button.setMinHeight(25);
                                        button.setGraphic(iconView);
                                        break;
                                case "Triangle":
                                        icon = new Image("file:src/main/java/ca/utoronto/utm/assignment2/paint/images/triangle.jpg");
                                        iconView = new ImageView(icon);
                                        iconView.setFitHeight(25);
                                        iconView.setFitWidth(25);
                                        button.setMinWidth(25);
                                        button.setMinHeight(25);
                                        button.setGraphic(iconView);
                                        break;
                                case "Curve":
                                        icon = new Image("file:src/main/java/ca/utoronto/utm/assignment2/paint/images/curve.jpg");
                                        iconView = new ImageView(icon);
                                        iconView.setFitHeight(25);
                                        iconView.setFitWidth(25);
                                        button.setMinWidth(25);
                                        button.setMinHeight(25);
                                        button.setGraphic(iconView);
                                        break;
                                case "Brush":
                                        icon = new Image("file:src/main/java/ca/utoronto/utm/assignment2/paint/images/brush.jpg");
                                        iconView = new ImageView(icon);
                                        iconView.setFitHeight(25);
                                        iconView.setFitWidth(25);
                                        button.setMinWidth(25);
                                        button.setMinHeight(25);
                                        button.setGraphic(iconView);
                                        break;
                                case "Eraser":
                                        icon = new Image("file:src/main/java/ca/utoronto/utm/assignment2/paint/images/eraser.jpg");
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
                if (selectedButton != null) {
                        selectedButton.setStyle("");
                }
                selectedButton.setStyle("-fx-border-color: transparent; -fx-focus-color: transparent;  -fx-border-color: darkblue; -fx-border-width: 2; -fx-border-radius: 5;");

        }

        /**
         * handle every click on the buttons
         * @param event
         */
        @Override
        public void handle(ActionEvent event) {
                if (selectedButton != null) {
                        selectedButton.setStyle("");
                }
                selectedButton = (Button) event.getSource();
                selectedButton.setStyle("-fx-border-color: transparent; -fx-focus-color: transparent;  -fx-border-color: darkblue; -fx-border-width: 2; -fx-border-radius: 5;");


                String command = (String) ((Button) event.getSource()).getUserData();
                view.getPaintPanel().setMode(command);
                System.out.println(command);
        }
}


