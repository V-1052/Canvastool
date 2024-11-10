package ca.utoronto.utm.assignment2.paint;


import javafx.application.Application;
import javafx.stage.Stage;

/**
 * The application and the entrance of the code
 */
public class Paint extends Application {

        PaintModel model; // Model
        View view; // View + Controller

        /**
         * Launches the application
         * @param args
         */
        public static void main(String[] args) {
                launch(args);
        }

        /**
         * set up everything needed
         * @param stage
         * @throws Exception
         */
        @Override
        public void start(Stage stage) throws Exception {

                this.model = new PaintModel();

                // View + Controller
                this.view = new View(model, stage);
        }
}
