package com.example.ratingsystemgui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class StartPageController {

    @FXML
    private Button StudentLoginButton;

    @FXML
    private Button TeacherLoginButton;

    @FXML
    private Button SignUp;

    @FXML
    private Button Back;

    @FXML
    void GoBack(ActionEvent event) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("VeryStart.fxml"));
        Scene scene = new Scene(root,600,400);
        Stage stage=(Stage) ( (Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }
    @FXML
    void GoToStudentLogin(ActionEvent event) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("StudentLogin.fxml"));
        Scene scene = new Scene(root,600,400);
        Stage stage=(Stage) ( (Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    void GoToTeacherLogin(ActionEvent event) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("TeacherLogin.fxml"));
        Scene scene = new Scene(root,600,400);
        Stage stage=(Stage) ( (Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }

}
