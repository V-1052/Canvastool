package ca.utoronto.utm.assignment2.paint;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.control.SelectionMode;
import javafx.scene.text.Text;
import javafx.scene.control.ListCell;
import java.util.ArrayList;
import java.util.Observable;
import java.util.Observer;
import javafx.scene.Node;

/**
 * LayerManagerPanel allows users to operate between layers
 */
public class LayerManagerPanel extends BorderPane implements EventHandler<MouseEvent>,
        Observer {
    private View view;
    private PaintModel model;
    private ListView<Node> Listview;
    private TextField newLayerNameField;
    private ArrayList<Layer> layers;
    private static int producedLayer = 1;

    /**
     * Construct a new LayerManagerPanel
     * @param model
     */
    public LayerManagerPanel(PaintModel model) {
        this.model = model;
        this.model.addObserver(this);
        layers = model.getLayers();
        Listview = new ListView<Node>();
        Listview.setMaxWidth(150);
        Listview.setMaxHeight(200);
        Listview.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);
        newLayerNameField = new TextField();
        newLayerNameField.setPromptText("Enter new layer name");
        Button addLayerButton = new Button("Add Layer");
        addLayerButton.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                String layerName = newLayerNameField.getText().trim();
                // Get input and trim any whitespace

                if (layerName.isEmpty()) {
                    // If the input field is empty, generate a default
                    // layer name and display a message
                    producedLayer++;
                    layerName = "new layer " + producedLayer;

                    System.out.println("Layer name is empty. Using default name: " + layerName);
                // Console message
                }

                // Create a new layer with the specified or default name
                model.addLayer(new Layer(layerName));

                // Clear the input field
                newLayerNameField.clear();
            }
        });
        Button deleteLayerButton = new Button("Delete Layer");
        deleteLayerButton.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                model.deleteLayer();
            }
        });
        HBox controlButtons = new HBox(10, addLayerButton, deleteLayerButton);
        controlButtons.setPadding(new Insets(10));

        VBox inputBox = new VBox(10, new Text("Layers:"), Listview, newLayerNameField);
        inputBox.setPadding(new Insets(10));

        this.setCenter(inputBox);
        this.setBottom(controlButtons);
        Listview.setStyle(
                "-fx-border-color: darkgray;" +
                        "-fx-border-width: 2;" +
                        "-fx-border-radius: 5;" +
                        "-fx-padding: 5;"
        );
        Listview.setStyle(
                "  -fx-selection-bar:pink;"
                        + "  -fx-selection-bar-text: black;"
        );
        Listview.setOnMouseClicked(this);
        update(null, null);
    }

    /**
     *
     * @param event
     */
    @Override
    public void handle(MouseEvent event) {
        int selectedIndex = Listview.getSelectionModel().getSelectedIndex();
        if (selectedIndex >= 0) {
            Layer selectedLayer = layers.get(selectedIndex);
            System.out.println("Selected layer: " + selectedLayer.getName());
            model.setLayer(selectedIndex);
        }
    }

    /**
     * Update the layer
     * @param o     the observable object.
     * @param arg   an argument passed to the {@code notifyObservers}
     *                 method.
     */
    @Override
    public void update(Observable o, Object arg) {
        Listview.getItems().clear();
        for (int i = 0; i < layers.size(); i++) {
            Label label = new Label(layers.get(i).getName());
            if (i == model.getCurrentLayer()) {
                // Wrap the label in an HBox and apply additional components (e.g., up/down buttons)
                Button down = new Button("down");
                down.setStyle(
                        "-fx-shape: 'M 360 360 L 340 280 L 360 300 L 380 280 L 360 360 '; " +
                                "-fx-min-width: 20px; " +
                                "-fx-min-height: 20px; " +
                                "-fx-pref-width: 20px; " +
                                "-fx-pref-height: 20px; "
                );
                down.setOnAction(new EventHandler<ActionEvent>() {
                    @Override
                    public void handle(ActionEvent event) {
                        model.moveLayerDown();
                    }
                });
                Button up = new Button("up");
                up.setStyle(
                        "-fx-shape: 'M 360 200 L 340 280 L 360 260 L 380 280 L 360 200 '; " +
                                "-fx-min-width: 20px; " +
                                "-fx-min-height: 20px; " +
                                "-fx-pref-width: 20px; " +
                                "-fx-pref-height: 20px; "
                );
                up.setOnAction(new EventHandler<ActionEvent>() {
                    @Override
                    public void handle(ActionEvent event) {
                        model.moveLayerUp();
                    }
                });
                HBox hBox = new HBox(label, up, down);
                hBox.setPadding(new Insets(10));

                // Apply border style to the selected layer
                hBox.setStyle("-fx-border-color: darkblue; -fx-border-width: 2; " +
                        "-fx-border-radius: 5;");
                Listview.getItems().add(hBox);
            } else {
                // For non-selected layers, just add the label without border
                label.setStyle("-fx-padding: 5;");
                Listview.getItems().add(label);
            }
        }
    }
}
