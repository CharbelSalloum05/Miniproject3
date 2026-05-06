package com.example.demo4final;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class
CRUDApp extends Application {
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(this.getClass().getResource("/com/example/demo4final/views/Login-view.fxml"));
        Scene scene = new Scene((Parent)fxmlLoader.load(), 460.0, 520.0);
        primaryStage.setResizable(false);
        primaryStage.setTitle("Login - AutoPro Garage Management System");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}