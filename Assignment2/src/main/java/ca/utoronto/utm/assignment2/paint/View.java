package ca.utoronto.utm.assignment2.paint;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.scene.canvas.Canvas;
import java.io.File;
import java.util.ArrayList;
import java.util.Observable;
import java.util.Observer;

/**
 * The view of the application
 */
public class View extends Canvas implements EventHandler<ActionEvent>, Observer {


        private PaintModel paintModel;
        private PaintPanel paintPanel;
        private ShapeChooserPanel shapeChooserPanel;
        private OutlineChooserPanel outlineChooserPanel;
        private ColorChoosePanel colorChosePanel;
        private ThicknessChooserPanel thicknessChooserPanel;
        private LayerManagerPanel layerManagerPanel;

    /**
     * Construct a new View
     * @param model
     * @param stage
     */
    public View(PaintModel model, Stage stage) {
            this.paintModel = model;
            this.paintPanel = new PaintPanel(this.paintModel);
            this.shapeChooserPanel = new ShapeChooserPanel(this);
            this.outlineChooserPanel = new OutlineChooserPanel(this);
            this.colorChosePanel = new ColorChoosePanel(this.paintPanel);
            this.thicknessChooserPanel = new ThicknessChooserPanel(this);
            this.layerManagerPanel = new LayerManagerPanel(model);
            ShapeDrawingCommand.setModel(model);

            BorderPane root = new BorderPane();
            HBox hbox = new HBox();
            hbox.getChildren().addAll(shapeChooserPanel, outlineChooserPanel, thicknessChooserPanel);
            root.setTop(createMenuBar());
            root.setCenter(this.paintPanel);
            root.setLeft(hbox);
            root.setBottom(colorChosePanel);
            root.setRight(layerManagerPanel);
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.setTitle("Paint");
            stage.show();
        }

    /**
     *
     * @return the related PaintModel
     */
    public PaintModel getPaintModel() {
        return this.paintModel;
    }

    // ugly way to do this?
        /*
        public void setMode(String mode){
            this.paintPanel.setMode(mode);
        }

         */

    /**
     *
     * @return the related PaintPanel
     */
    public PaintPanel getPaintPanel() {
        return this.paintPanel;
    }

    /**
     *
     * @return the menubar
     */
    private MenuBar createMenuBar() {

        MenuBar menuBar = new MenuBar();
        Menu menu;
        MenuItem menuItem;

        // A menu for File

        menu = new Menu("File");

        menuItem = new MenuItem("New");
        menuItem.setOnAction(this);
        menu.getItems().add(menuItem);

        menuItem = new MenuItem("Open");
        menuItem.setOnAction(this);
        menu.getItems().add(menuItem);

        menuItem = new MenuItem("Save");
        menuItem.setOnAction(this);
        menu.getItems().add(menuItem);

        menu.getItems().add(new SeparatorMenuItem());

        menuItem = new MenuItem("Exit");
        menuItem.setOnAction(this);
        menu.getItems().add(menuItem);

        menuBar.getMenus().add(menu);

        // Another menu for Edit

        menu = new Menu("Edit");

        menuItem = new MenuItem("Cut");
        menuItem.setOnAction(this);
        menu.getItems().add(menuItem);

        menuItem = new MenuItem("Copy");
        menuItem.setOnAction(this);
        menu.getItems().add(menuItem);

        menuItem = new MenuItem("Paste");
        menuItem.setOnAction(this);
        menu.getItems().add(menuItem);

        menu.getItems().add(new SeparatorMenuItem());
        menuItem = new MenuItem("Undo");
        menuItem.setOnAction(this);
        menu.getItems().add(menuItem);

        menuItem = new MenuItem("Redo");
        menuItem.setOnAction(this);
        menu.getItems().add(menuItem);

        menuBar.getMenus().add(menu);

        return menuBar;
    }


    /**
     * handle the mouse clicks on the menubar
     * @param event
     */
    @Override
        public void handle(ActionEvent event) {
                System.out.println(((MenuItem) event.getSource()).getText());
                String command = ((MenuItem) event.getSource()).getText();
                System.out.println(command);
                
                if (command.equals("Exit")) {
                        Platform.exit();
                } else if (command.equals("New")) {
                    Command newCommand = new NewCommand(paintModel);
                    newCommand.execute();
                } else if (command.equals("Save")) {
                    FileChooser fileChooser = new FileChooser();
                    fileChooser.setTitle("Save");
                    fileChooser.getExtensionFilters().add(
                        new FileChooser.ExtensionFilter("Text Files", "*.txt")
                    );
                    File file = fileChooser.showSaveDialog(null);
                    if (file != null) {
                        Command saveCommand = new SaveCommand(paintModel, file);
                        saveCommand.execute();
                    }
                } else if (command.equals("Open")) {
                    FileChooser fileChooser = new FileChooser();
                    fileChooser.setTitle("Open");
                    fileChooser.getExtensionFilters().add(
                        new FileChooser.ExtensionFilter("Text Files", "*.txt")
                    );
                    File file = fileChooser.showOpenDialog(null);
                    if (file != null) {
                        Command openCommand = new OpenCommand(paintModel, file);
                        openCommand.execute();
                        paintModel.update();
                    }
                }else if (command.equals("Undo")) {
                    paintModel.undo();
                }
        }
    public void update(Observable o, Object arg) {
    }

}
