import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.geometry.Insets;

public class Exercise16_17 extends Application
 {
    private Text text = new Text("Show Colors");
    private Slider redSlider = new Slider(0,1,0);
    private Slider greenSlider = new Slider(0,1,0);
    private Slider blueSlider = new Slider(0,1,0);
    private Slider opacitySlider = new Slider(0,1,1);

    @Override
    public void start(Stage primaryStage){
        //set up the text
        text.setFont(Font.font("Arial", FontWeight.BOLD, 40));
        //grid pane for sliders and labels
        GridPane pane = new GridPane();
        pane.setHgap(10);
        pane.setVgap(10);
        pane.setPadding(new Insets(10));
        pane.setAlignment(Pos.CENTER);
        // create the labels
        Label redLabel = new Label("Red");
        Label greenLabel = new Label("Green");
        Label blueLabel = new Label("Blue");
        Label opacityLabel = new Label("Opacity");
        //configure the sliders
        redSlider.setShowTickMarks(true);
        redSlider.setShowTickLabels(true);
        greenSlider.setShowTickMarks(true);
        greenSlider.setShowTickLabels(true);
        blueSlider.setShowTickMarks(true);
        blueSlider.setShowTickLabels(true);
        opacitySlider.setShowTickLabels(true);
        opacitySlider.setShowTickMarks(true);
        // set preferred width for the sliders
        redSlider.setPrefWidth(300);
        greenSlider.setPrefWidth(300);
        blueSlider.setPrefWidth(300);
        opacitySlider.setPrefWidth(300);
        //add components to the grid
        pane.add(redLabel, 0,0);
        pane.add(redSlider, 1, 0);
        pane.add(greenLabel, 0, 1);
        pane.add(greenSlider, 1, 1);
        pane.add(blueLabel, 0, 2);
        pane.add(blueSlider, 1, 2);
        pane.add(opacityLabel, 0, 3);
        pane.add(opacitySlider,1, 3);
        // set up listeners for the sliders
        redSlider.valueProperty().addListener(e -> updateColor());
        greenSlider.valueProperty().addListener(e -> updateColor());
        blueSlider.valueProperty().addListener(e -> updateColor());
        opacitySlider.valueProperty().addListener(e -> updateColor());
        // border pane layout
        BorderPane borderPane = new BorderPane();
        borderPane.setCenter(text);
        borderPane.setBottom(pane);
        borderPane.setAlignment(text, Pos.CENTER);

        Scene scene = new Scene(borderPane, 450, 300);
        primaryStage.setTitle("Module 5 Assignment 3");
        primaryStage.setScene(scene);
        primaryStage.show();
        
    }
// Method to update text color based on slider values
    private void updateColor(){
        double red = redSlider.getValue();
        double green = greenSlider.getValue();
        double blue = blueSlider.getValue();
        double opacity = opacitySlider.getValue();

        text.setFill(Color.color(red, green, blue, opacity));
    }
    public static void main(String[] args){
        launch(args);
    }

}
