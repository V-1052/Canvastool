package ca.utoronto.utm.assignment2.paint;

import javafx.event.ActionEvent;
import javafx.event.Event;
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
import java.util.Observable;
import java.util.Observer;
import javafx.scene.Node;

import javax.swing.*;

public class LayerManagerPanel extends BorderPane implements EventHandler<MouseEvent>,
        Observer {
    private View view;
    private PaintModel model;
    private ListView<Node> layerListView;
    private TextField newLayerNameField;

    public LayerManagerPanel(PaintModel model) {
        this.model = model;
        this.model.addObserver(this);
        layerListView = new ListView<Node>();
        layerListView.setMaxWidth(100);
        layerListView.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);

        newLayerNameField = new TextField();
        newLayerNameField.setPromptText("Enter new layer name");
        Button addLayerButton = new Button("Add Layer");
        Button deleteLayerButton = new Button("Delete Layer");
        // 布局控制按钮
        HBox controlButtons = new HBox(10, addLayerButton, deleteLayerButton);
        controlButtons.setPadding(new Insets(10));

        VBox inputBox = new VBox(10, new Text("Layers:"), layerListView, newLayerNameField);
        inputBox.setPadding(new Insets(10));

        this.setCenter(inputBox);
        this.setBottom(controlButtons);
        layerListView.setStyle(
                "-fx-border-color: darkgray;" +  // 边框颜色
                        "-fx-border-width: 2;" +        // 边框宽度
                        "-fx-border-radius: 5;" +       // 边框圆角半径
                        "-fx-padding: 5;"               // 内边距
        );
        layerListView.setStyle(
                "  -fx-selection-bar: pink;" // 选中项背景色
                        + "  -fx-selection-bar-text: yellow;" // 选中项文字颜色
        );
        layerListView.setOnMouseClicked(this);
        update(null, null);
    }



    @Override
    public void handle(MouseEvent event) {

    }

    @Override
    public void update(Observable o, Object arg) {
        layerListView.getItems().clear(); // 清空当前的图层显示

        // 从模型中获取图层列表并更新 ListView
        for (Layer layer : model.getLayers()) {
            Button button = new Button(layer.getName());
            button.setStyle("-fx-background-color: lightblue; -fx-padding: 5;");
            button.setStyle("-fx-shape: 'M 0 0 L 1 0.5 L 0 -0.5 Z'; " +
                    "-fx-min-width: 50px; -fx-min-height: 50px; " +
                    "-fx-background-color: lightblue;");
            button.setOnAction(new EventHandler<ActionEvent>() {
                @Override
                public void handle(ActionEvent event) {
                    model.moveLayerDown();
                }
            });
            Label label = new Label(layer.getName());
            HBox hBox = new HBox(label);
            hBox.setPadding(new Insets(10));
            layerListView.getItems().addAll(button,hBox);
        }
    }
}
