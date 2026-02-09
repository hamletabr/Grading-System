package com.example.ratingsystemgui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class VeryStartController {

    @FXML
    private Button L;

    @FXML
    private Button S;

    @FXML
    void Log(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(Launcher.class.getResource("StartPage.fxml"));
        Scene scene = new Scene(root,600,400);
        Stage stage=(Stage) ( (Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    void Signup(ActionEvent event) throws IOException{
        Parent root = FXMLLoader.load(Launcher.class.getResource("StudentRegPage.fxml"));
        Scene scene = new Scene(root,600,400);
        Stage stage=(Stage) ( (Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }
}