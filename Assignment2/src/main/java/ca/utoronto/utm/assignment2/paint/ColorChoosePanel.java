package ca.utoronto.utm.assignment2.paint;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;

/**
 * ColorChoosePanel allows the users to select color.
 */
public class ColorChoosePanel extends HBox implements EventHandler<ActionEvent> {
    private PaintPanel paintPanel;
    private Button[] colorButtons;
    private Color[] colors = {
            Color.BLACK, Color.RED, Color.GREEN, Color.BLUEVIOLET,
            Color.PALEGOLDENROD, Color.ORANGE, Color.PURPLE, Color.LIGHTPINK,
            Color.BROWN, Color.GRAY
    };
    private Button selectedButton = null; // Track the currently selected button

    /**
     * Construct a new instance of ColorChoosePanel
     * @param paintPanel
     */
    public ColorChoosePanel(PaintPanel paintPanel) {
        this.paintPanel = paintPanel;
        colorButtons = new Button[colors.length];

        // Set spacing and center alignment in the HBox
        this.setSpacing(10);
        this.setStyle("-fx-alignment: center;"); // Center the buttons

        // Create buttons and add them to HBox
        for (int i = 0; i < colors.length; i++) {
            Button button = new Button();
            button.setMinWidth(25);
            button.setMinHeight(25);
            button.setStyle("-fx-background-color: " + toHexString(colors[i]) + "; -fx-border-color: transparent;");

            this.getChildren().add(button);
            button.setOnAction(this);
            colorButtons[i] = button;
        }
    }

    /**
     * Handling mouse events, set the current color
     * @param event
     */
    @Override
    public void handle(ActionEvent event) {
        Button sourceButton = (Button) event.getSource();
        int index = -1;

        // Find the index of the clicked button
        for (int i = 0; i < colorButtons.length; i++) {
            if (colorButtons[i] == sourceButton) {
                index = i;
                break;
            }
        }

        if (index != -1) {
            paintPanel.setColor(colors[index]); // Set the drawing color in the PaintPanel

            // Handle the "clicked" effect
            if (selectedButton != null) {
                // Reset the previously selected button's style
                selectedButton.setStyle("-fx-background-color: " + toHexString(colors[getColorIndex(selectedButton)]) + "; -fx-border-color: transparent;");
            }

            // Apply the style for the newly selected button
            sourceButton.setStyle("-fx-background-color: " + toHexString(colors[index]) + "; -fx-border-color: black; -fx-border-width: 3px;");
            selectedButton = sourceButton; // Update the selected button reference
        }
    }

    // Helper method to convert Color to Hex string
    private String toHexString(Color color) {
        return String.format("#%02X%02X%02X",
                (int)(color.getRed()*255),
                (int)(color.getGreen()*255),
                (int)(color.getBlue()*255));
    }

    // Helper method to get color index from the button
    private int getColorIndex(Button button) {
        for (int i = 0; i < colorButtons.length; i++) {
            if (colorButtons[i] == button) {
                return i;
            }
        }
        return -1;
    }
}
