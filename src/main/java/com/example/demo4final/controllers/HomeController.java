package com.example.demo4final.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class HomeController {
    @FXML
    private Button OrderMngBtn;

    @FXML
    private Button carPartsMngBtn;

    @FXML
    void openOrderMng(ActionEvent event) throws Exception {
        openManagementWindow("/com/example/demo4final/views/order-view.fxml", "Service Orders - AutoPro Garage", OrderMngBtn);
    }

    @FXML
    void openCarPartsManagement(ActionEvent event) throws Exception {
        openManagementWindow("/com/example/demo4final/views/CarPart-view.fxml", "Parts Inventory - AutoPro Garage", carPartsMngBtn);
    }

    private void openManagementWindow(String fxmlPath, String title, Button menuButton) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(this.getClass().getResource(fxmlPath));
        Parent root = fxmlLoader.load();
        Scene scene = new Scene(root, 1282.0, 690.0);
        Stage stage = new Stage();
        stage.setResizable(false);
        stage.setTitle(title);
        stage.initOwner(menuButton.getScene().getWindow());
        stage.setScene(scene);
        menuButton.setDisable(true);
        stage.setOnHidden(hiddenEvent -> menuButton.setDisable(false));
        stage.show();
    }
}
