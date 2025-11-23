import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class DisplayFourImages extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Create a GridPane
        GridPane pane = new GridPane();
        pane.setPadding(new Insets(10, 10, 10, 10)); // Add padding around the grid
        pane.setHgap(5); // Set horizontal gap between cells
        pane.setVgap(5); // Set vertical gap between cells

        // Create Image objects for each image
        // Replace "image1.png", "image2.png", etc., with the actual paths to your image
        // files
        Image image1 = new Image("file:image1.png");
        Image image2 = new Image("file:image2.png");
        Image image3 = new Image("file:image3.png");
        Image image4 = new Image("file:image4.png");

        // Create ImageView objects from the Image objects
        ImageView imageView1 = new ImageView(image1);
        ImageView imageView2 = new ImageView(image2);
        ImageView imageView3 = new ImageView(image3);
        ImageView imageView4 = new ImageView(image4);

        // Add the ImageViews to the GridPane at specific column and row indices
        pane.add(imageView1, 0, 0); // Column 0, Row 0
        pane.add(imageView2, 1, 0); // Column 1, Row 0
        pane.add(imageView3, 0, 1); // Column 0, Row 1
        pane.add(imageView4, 1, 1); // Column 1, Row 1

        // Create a scene and place it in the stage
        Scene scene = new Scene(pane);
        primaryStage.setTitle("Display Four Images"); // Set the stage title
        primaryStage.setScene(scene); // Place the scene in the stage
        primaryStage.show(); // Display the stage
    }

    public static void main(String[] args) {
        launch(args);
    }
}