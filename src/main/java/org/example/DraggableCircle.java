package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class DraggableCircle extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    private double offsetX;
    private double offsetY;
    public void start(Stage primaryStage) {
        Pane pane=new Pane();
        pane.setPrefSize(500,400);
        Circle circle=new Circle(250,200,40);
        circle.setFill(Color.CORAL);
        circle.setOnMouseDragged(e->{
            circle.setCenterX(e.getSceneX()-offsetX);
            circle.setCenterY(e.getSceneY()-offsetY);
            circle.setFill(Color.TOMATO);
        });
        circle.setOnMouseReleased(e->{
            circle.setFill(Color.CORAL);
        });
        pane.getChildren().add(circle);
        Scene scene=new Scene(pane,500,400);
        primaryStage.setTitle("Draggable Circle");
        primaryStage.setScene(scene);
        primaryStage.show();


    }
}
