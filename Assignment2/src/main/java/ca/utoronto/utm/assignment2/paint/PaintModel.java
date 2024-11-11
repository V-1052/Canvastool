package ca.utoronto.utm.assignment2.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

import java.util.*;

/**
 * PaintModel stores the basic information of the canvas, including the current color,
 * existing shapes and other options
 */
public class PaintModel extends Observable {

        private ArrayList<Layer> layers=
                new ArrayList<Layer>(Arrays.asList(new Layer("new layer 1")));

        private int currentLayer=0;
        private Color color = Color.BLACK;
        private boolean outline = false;
        private int size = 1;
        private GraphicsContext g2d;

        /**
         * Add a GraphicsContext
         * @param g2d
         */
        public void addG2d(GraphicsContext g2d) {
                this.g2d = g2d;
        }

        /**
         * add a new shape to this.shapes
         * @param shape
         */
        public void addShape(Shape shape){
                layers.get(getCurrentLayer()).addCommand(new ShapeDrawingCommand(shape));
                this.setChanged();
                this.notifyObservers();
        }


        /**
         *
         * @return the last shape
         */
        public Shape getLastShape(){
                if(currentLayer != -1) {return getLayers().get(getCurrentLayer()).getLastShape();}
                return null;
        }

        /**
         * Update the changes
         */
        public void update(){
                setChanged();notifyObservers();
        }

        public ArrayList<Layer> getlayers(){
                return layers;
        }

        /**
         * set the current color
         * @param color
         */

        public void setColor(Color color){
                this.color=color;
        }

        /**
         *
         * @return the current color
         */
        public Color getColor(){
                return color;
        }

        /**
         * set the current drawing style to be outline or not
         * @param outline
         */
        public void setOutline(boolean outline){
                this.outline=outline;
        }

        /**
         *
         * @return if the user is drawing outlines
         */
        public boolean getOutline(){
                return outline;
        }

        /**
         * set the size of the line or brush/eraser
         * @param size
         */
        public void setSize(int size){
                this.size=size;
        }

        /**
         *
         * @return the size of the line or brush/eraser
         */
        public int getSize(){
                return size;
        }

        /**
         *
         * @return GraphicsContext
         */
        public GraphicsContext getG2d(){
                return g2d;
        }

        /**
         *
         * @return the layers
         */
        public ArrayList<Layer> getLayers() {
                return layers;
        }

        /**
         *
         * @return the current layer
         */
        public int getCurrentLayer(){
                return currentLayer;
        }

        public Layer getLayer(){
                return layers.get(getCurrentLayer());
        }


        /**
         * set the current layer
         * @param layer
         */
        public void setLayer(int layer){
                currentLayer=layer;
                this.setChanged();
                this.notifyObservers();
        }

        /**
         *
         * @param layer
         */
        public void addLayer(Layer layer){
                layers.add(layer);
                this.setChanged();
                this.notifyObservers();
                System.out.println(layers.size());
        }

        /**
         * switch between layers
         * @param newLayer
         */
        public void changeLayer(int newLayer){
                currentLayer=newLayer;
        }

        /**
         * Undo the last command
         */
        public void undo(){
                if (onVaildLayer()){
                        getLayer().undo();
                        update();
                }
                else {
                        System.out.println("Layer not valid, Cannot undo");
                }
        }
        /**
         * Redo the last command
         */
        public void redo(){
                if (onVaildLayer()){
                        getLayer().redo();
                        update();
                }
                else {
                        System.out.println("Layer not valid, Cannot redof");
                }
        }

        /**
         * move the layer one level up
         */
        public void moveLayerUp(){
                if (currentLayer == 0) {
                        System.out.println("The layer is already at the top and " +
                                "cannot be moved up");
                }
                else{
                        Collections.swap(layers, currentLayer, currentLayer - 1);
                        currentLayer--;
                        update();
                }
        }

        /**
         * move the layer one level down
         */
        public void moveLayerDown(){
                if (currentLayer == layers.size() - 1) {
                        System.out.println("The layer is already at the buttom and" +
                                " " +
                                "cannot be moved down");
                }
                else{
                        Collections.swap(layers, currentLayer, currentLayer + 1);
                        currentLayer++;
                        update();
                }
        }

        /**
         * Delete the selected layer
         */
        public void deleteLayer(){
                if (layers.size() >0 && currentLayer >= 0) {
                layers.remove(currentLayer);
                setLayer(layers.size()-1);
        }
        else {
                System.out.println("Layer not valid, Cannot delete layer");
        }
        }

        /**
         *
         * @return true if the current layer is valid
         */
        public boolean onVaildLayer(){
                return currentLayer >= 0;
        }
}
