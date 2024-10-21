package ca.utoronto.utm.assignment2.paint;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;

public class ShapeChooserPanel extends GridPane implements EventHandler<ActionEvent> {

        private View view;

        public ShapeChooserPanel(View view) {
                this.view = view;

                String[] buttonLabels = { "Circle", "Rectangle", "Square", "Squiggle", "Polyline" };

                int row = 0;
                for (String label : buttonLabels) {
                        Button button = new Button();

                        switch (label) {
                                case "Circle":
                                        button.setMinWidth(25);
                                        button.setMinHeight(25);
                                        button.setStyle("-fx-background-radius: 50; " );
                                        break;
                                case "Rectangle":
                                        button.setMinWidth(50);
                                        button.setMinHeight(25);
                                        break;
                                case "Square":
                                        button.setMinWidth(25);
                                        button.setMinHeight(25);
                                        break;
                                case "Squiggle":
                                        button.setMinWidth(50);
                                        button.setMinHeight(15);
                                        button.setStyle("-fx-shape: 'M 0 15 Q 25 0, 50 15 T 100 15';");
                                        break;
                                case "Polyline":
                                        button.setMinWidth(50);
                                        button.setMinHeight(15);
                                        button.setStyle("-fx-shape: 'M 0 30 L 25 10 L 50 30 L 75 10 L 100 30'; ");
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
                view.setMode(command);
                System.out.println(command);
        }
}


