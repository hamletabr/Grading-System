package com.example.ratingsystemgui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;

import java.lang.*;
import java.sql.*;

import javafx.stage.Stage;

public class LoginController {

    @FXML
    private TextField LoginUsername;

    @FXML
    private PasswordField LoginPassword;

    @FXML
    private Button login;

    @FXML
    private Label wronglogpass;

    @FXML
    void loginS(ActionEvent event) throws Exception {
        String username=LoginUsername.getText();
        String password=LoginPassword.getText();

        try{
            Boolean flag1=Boolean.FALSE,flag2=Boolean.FALSE;
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/Rating_system","root","Trustclosests04");
            Statement stmt=con.createStatement();
            ResultSet rs=stmt.executeQuery("select Students.studentID,Students.name, Students.surname, UserpassS.username,UserpassS.pass\n" +
                    "from Students\n" +
                    "Inner join UserpassS\n" +
                    "on Students.userpassID=userpassS.ID;");

            while(rs.next()) {
                String user=rs.getString("username");
                String pass=rs.getString("pass");
                if (user.equals(username)) {
                    flag1=Boolean.TRUE;
                    if (pass.equals(password)){
                        flag2=Boolean.TRUE;
                    }
                    break;
                }
            }

            if (flag1) {
                if (flag2) {
                    FXMLLoader loader=new FXMLLoader(getClass().getResource("StudentProfile.fxml"));
                    Parent root;
                    root = loader.load();
                    StudentProfileController studentprofilecontroller=loader.getController();
                    String Fullname=rs.getString("name")+" "+rs.getString("surname");
                    studentprofilecontroller.DisplayFullname(Fullname);
                    studentprofilecontroller.uspass(password);
                    Scene scene = new Scene(root,600,400);
                    Stage stage=(Stage) ( (Node) event.getSource()).getScene().getWindow();
                    stage.setScene(scene);
                    stage.show();
                    return;
                }
                else {
                    wronglogpass.setText("your password was incorrect");
                }
            }
            else {
                wronglogpass.setText("wrong login/password was entered");
            }
            con.close();
        }catch(Exception e){
            wronglogpass.setText("Exception");
        }
    }

    @FXML
    void loginT(ActionEvent event) throws Exception {

        String username=LoginUsername.getText();
        String password=LoginPassword.getText();

        wronglogpass.setText("");


        try{
            Boolean flag1=Boolean.FALSE,flag2=Boolean.FALSE;
            System.out.println("no");
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/Rating_system","root","Trustclosests04");
            Statement stmt=con.createStatement();

            ResultSet rs=stmt.executeQuery("select Teachers.TeacherID,Teachers.TeacherFullname,userpassT.username, userpassT.pass\n" +
                    "from Teachers\n" +
                    "Inner join userpassT\n" +
                    "on UserpassT.ID=Teachers.userpassID;");

            while(rs.next()) {
                String user=rs.getString("username");
                String pass=rs.getString("pass");
                if (user.equals(username)) {
                    flag1=Boolean.TRUE;
                    if (pass.equals(password)){
                        flag2=Boolean.TRUE;
                    }

                    break;
                }
            }

            if (flag1) {
                if (flag2) {
                    FXMLLoader loader=new FXMLLoader(getClass().getResource("TeacherProfile.fxml"));
                    Parent root;
                    root = loader.load();
                    TeacherProfileController teacherprofilecontroller=loader.getController();
                    String Fullname=rs.getString("TeacherFullname");
                    teacherprofilecontroller.DisplayFull(Fullname);
                    teacherprofilecontroller.ShowGradeHistory();
                    Scene scene = new Scene(root,600,400);
                    Stage stage=(Stage) ( (Node) event.getSource()).getScene().getWindow();
                    stage.setScene(scene);
                    stage.show();
                    return;
                }
                else {
                    wronglogpass.setText("your password was incorrect");
                }
            }
            else {
                wronglogpass.setText("wrong login/password was entered");
            }
            con.close();
        }catch(Exception e){
            wronglogpass.setText("chancav");
        }
    }

    @FXML
    void GoBack(ActionEvent event) throws Exception{
        Parent root = FXMLLoader.load(getClass().getResource("StartPage.fxml"));
        Scene scene = new Scene(root,600,400);
        Stage stage=(Stage) ( (Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }


}