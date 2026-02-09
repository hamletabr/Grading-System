package com.example.ratingsystemgui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.w3c.dom.Text;

import java.sql.*;


public class StudentRegPageController {
    @FXML
    private TextField Name;

    @FXML
    private TextField SurName;

    @FXML
    private TextField Username;

    @FXML
    private PasswordField Passowrd;

    @FXML
    private PasswordField RepPassword;

    @FXML
    private TextField Clas;

    @FXML
    private Button CreateButton;

    @FXML
    private Label Mess;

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
    public void CreateAccount(ActionEvent event) throws Exception {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/Rating_system", "root", "Trustclosests04");
            Statement stmt = con.createStatement();
            String name=Name.getText();
            String surname= SurName.getText();
            String username=Username.getText();
            String password=Passowrd.getText();
            String reppassword=RepPassword.getText();
            String clas=Clas.getText();
            if (name.isBlank()||surname.isBlank()||password.isBlank()||reppassword.isBlank()||clas.isBlank()){
                Mess.setText("Please fill in all the fields");
                return;
            }
            if (!password.equals(reppassword)){
                Mess.setText("Password fields does not match");
                return;
            }
            Mess.setText("");
            ResultSet sr=stmt.executeQuery("select*from UserpassS;");
            while (sr.next()){
                if (sr.getString("username").equals(username)){
                        Mess.setText("Username already exists");
                        return;
                    }
                }
            stmt.executeUpdate("insert into userpassS(username,pass) values('"+ username +"','"+ password +"');");
            ResultSet rs=stmt.executeQuery("select ID from userpassS where username='"+ username +"' and pass='"+ password +"';");
            rs.next();
            int ID=rs.getInt("ID");
            stmt.executeUpdate("insert into Students(name,surname,class,userpassID)values('"+ name +"','"+ surname +"','"+ clas +"','"+ ID +"');");
            Parent root = FXMLLoader.load(getClass().getResource("StudentLogin.fxml"));
            Scene scene = new Scene(root,600,400);
            Stage stage=(Stage) ( (Node) event.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.show();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
    }
}
