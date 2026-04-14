package org.example;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import static javafx.scene.paint.Color.*;

public class MouseCoords extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        StackPane pane=new StackPane();
        pane.setPrefSize(400,300);
        pane.setStyle("-fx-background-color: lightblue;");
        Label label=new Label("Move the mouse over the pane");
        label.setStyle("-fx-font-size: 14px;");
        pane.setOnMouseMoved(e->{
            label.setText(String.format("X: %.1f   Y: %.1f", e.getX(), e.getY()));
        });
        pane.setOnMouseClicked(e->{
            int r=(int)(Math.random()*256);
            int g=(int)(Math.random()*256);
            int b=(int)(Math.random()*256);
            pane.setStyle(String.format("-fx-background-color: rgb(%d,%d,%d);", r, g, b));
        });
        pane.setOnMouseExited(e->{
            label.setText("Move the mouse over the pane");
        });
        BorderPane root=new BorderPane();
        root.setCenter(pane);
        root.setBottom(label);
        BorderPane.setAlignment(label, Pos.CENTER);
        Scene scene=new Scene(root,400,300);
        primaryStage.setTitle("Mouse Coordinates");
        primaryStage.setScene(scene);
        primaryStage.show();

    }
}
