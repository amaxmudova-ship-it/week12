package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class KeyLogger extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        TextField textField=new TextField();
        textField.setPromptText("Type here...");
        TextArea logArea=new TextArea();
        logArea.setEditable(false);
        logArea.setPrefRowCount(5);
        textField.setOnKeyPressed(e->{
            logArea.appendText(String.format("PRESSED | Code: %s | Shift: %b | Ctrl: %b\n",
                    e.getCode(), e.isShiftDown(), e.isControlDown()));
        });
        textField.setOnKeyReleased(e->{
            logArea.appendText(String.format("RELEASED | Code: %s\n",
                    e.getCode()));
        });
        textField.setOnKeyTyped(e->{
            logArea.appendText(String.format("TYPED | Char: %s\n",
                    e.getCharacter()));
        });
        Button clear=new Button("Clear Log");
        clear.setOnAction(e->logArea.clear());
        VBox root=new VBox(10);
        root.setPadding(new Insets(20));
        root.getChildren().addAll(textField,logArea,clear);
        Scene scene=new Scene(root,420,320);
        primaryStage.setTitle("Key Event Logger");
        primaryStage.setScene(scene);
        primaryStage.show();
        textField.requestFocus();


    }
}
