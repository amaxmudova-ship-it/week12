package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javafx.scene.control.Label;

public class SimpleCalc extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        Label text1 = new Label("Number 1");
        Label text2 = new Label("Number 2");
        Label result = new Label("Result: ");
        TextField t1 = new TextField();
        TextField t2 = new TextField();
        TextField res = new TextField();
        res.setEditable(false);

        Button calc=new Button("Calculate");
        Button clear=new Button("Clear");

        calc.setOnAction(e->{
            try{
                double num1=Double.parseDouble(t1.getText());
                double num2=Double.parseDouble(t2.getText());
                double sum=num1+num2;
                res.setText(String.format("Sum:%.2f",sum));

            } catch (NumberFormatException ex){
                res.setText("Invalid Input");
            }



        });
        clear.setOnAction(e->{
            t1.clear();;
            t2.clear();
            res.clear();
        });
        GridPane grid=new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));
        grid.setAlignment(Pos.CENTER);

        grid.add(text1,0,0);
        grid.add(t1,1,0);
        grid.add(text2,0,1);
        grid.add(t2,1,1);
        grid.add(result,0,2);
        grid.add(res,1,2);
        grid.add(calc,0,3);
        grid.add(clear,1,3);
        Scene scene=new Scene(grid,350,200);
        primaryStage.setTitle("Simple Calculator");
        primaryStage.setScene(scene);
        primaryStage.show();


    }
}
