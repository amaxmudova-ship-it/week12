package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class KeyboardMove extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        Pane pane=new Pane();
        pane.setPrefSize(500,400);
        Rectangle rectangle=new Rectangle(60,40);
        rectangle.setX(220);
        rectangle.setY(180);
        rectangle.setFill(Color.BLUE);
        TextField textField=new TextField();
        textField.setEditable(false);
        updateText(textField,rectangle);
        pane.getChildren().add(rectangle);
        BorderPane root=new BorderPane();
        root.setCenter(pane);
        root.setBottom(textField);
        Scene scene=new Scene(root,500,440);
        scene.setOnKeyPressed(e->{
            double x=rectangle.getX();
            double y=rectangle.getY();
            if(e.getCode()== KeyCode.UP){
                y-=10;
            } else if(e.getCode()==KeyCode.DOWN){
                y+=10;
            }else if(e.getCode()==KeyCode.LEFT){
                x-=10;
            } else if(e.getCode()==KeyCode.RIGHT){
                x+=10;
            }
            x=Math.max(0,Math.min(x,500-60));
            y=Math.max(0,Math.min(y,400-40));
            rectangle.setX(x);
            rectangle.setY(y);
            updateText(textField,rectangle);
        });
        root.requestFocus();
        primaryStage.setTitle("Keyboard Move");
        primaryStage.setScene(scene);
        primaryStage.show();


    }
    private void updateText(TextField textField, Rectangle rectangle){
        textField.setText("X: "+(int)rectangle.getX()+"  Y: "+(int)rectangle.getY());
    }
}
