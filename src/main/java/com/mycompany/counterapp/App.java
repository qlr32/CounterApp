package com.mycompany.counterapp;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {
@Override
public void start(Stage stage) {
Button btn = new Button("Click Me");
btn.setOnAction(e -> System.out.println("Hello JavaFX"));

VBox root = new VBox(10, btn);
Scene scene = new Scene(root, 300, 200);
stage.setScene(scene);
stage.setTitle("JavaFX Demo");
stage.show();
}
}

