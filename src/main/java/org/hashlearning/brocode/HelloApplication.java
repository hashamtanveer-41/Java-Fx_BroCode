package org.hashlearning.brocode;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Group;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;


import java.io.IOException;
public class HelloApplication extends Application {


    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("hello-view.fxml"));

//        Group root = new Group();
         stage.setScene(new Scene(root,600, 600,  Color.LIGHTBLUE));
         stage.setTitle("hii");



//        Text text =new Text();
//        text.setText("Hi Hashim its your first GUI program.....");
//        text.setX(50);
//        text.setY(50);
//        text.setFont(Font.font("Verdena", 50));
//        text.setFill(Color.LIMEGREEN);

//        Line line = new Line();
//
//        Rectangle rectangle = new Rectangle();
//        rectangle.setX(100);
//        rectangle.setY(100);
//        rectangle.setWidth(100);
//        rectangle.setHeight(200);
//        rectangle.setFill(Color.LIME);
//        rectangle.setStrokeWidth(5);
//        rectangle.setStroke(Color.BLACK);
//
//        Polygon triangle = new Polygon();
//        triangle.getPoints().setAll(200.0, 200.0,
//                                    300.0, 300.0,
//                                    200.0, 300.0);
//        triangle.setFill(Color.DARKVIOLET);
//
//        Circle circle = new Circle();
//        circle.setCenterX(350);
//        circle.setCenterY(350);
//        circle.setRadius(29);
//        circle.setFill(Color.ORANGE);
//
//        Image image = new Image("file:D:/JavaFx/BroCode/src/main/java/fda.jpeg");
//        ImageView imageView = new ImageView(image);
//        imageView.setX(400);
//        imageView.setY(400);
//
//        root.getChildren().add(text);
//        root.getChildren().add(rectangle);
//        root.getChildren().add(triangle);
//        root.getChildren().add(circle);
//       root.getChildren().add(imageView);
        stage.show();
    }
}