package com.example.ratingsystemgui;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ResourceBundle;

public class AddGradesController implements Initializable {


    @FXML
    private Button BackButton;

    @FXML
    private ChoiceBox<String> Grade1;

    @FXML
    private ChoiceBox<String> Grade2;

    @FXML
    private ChoiceBox<String> Grade3;

    @FXML
    private ChoiceBox<String> Grade4;

    @FXML
    private ChoiceBox<String> Grade5;

    @FXML
    private Button SubmitButton;

    @FXML
    private Label TeacherFullName;

    @FXML
    private TextField StudentName;

    @FXML
    private TextField StudentSurname;

    @FXML
    private Label ErrorField;

    @FXML
    private Label ErrorField2;

    @FXML
    private Label ErrorField3;

    @FXML
    private TextField SubjectField;
    ObservableList<String> GradeScale= FXCollections.observableArrayList("Not selected","1","2","3","4","5","6","7");

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        Grade1.setValue("Not selected");
        Grade1.setItems(GradeScale);

        Grade2.setValue("Not selected");
        Grade2.setItems(GradeScale);

        Grade3.setValue("Not selected");
        Grade3.setItems(GradeScale);

        Grade4.setValue("Not selected");
        Grade4.setItems(GradeScale);

        Grade5.setValue("Not selected");
        Grade5.setItems(GradeScale);
    }

    @FXML
    void GoBack(ActionEvent event) throws Exception{
        FXMLLoader loader=new FXMLLoader(getClass().getResource("TeacherProfile.fxml"));
        Parent root;
        root = loader.load();
        TeacherProfileController teacherprofilecontroller=loader.getController();
        teacherprofilecontroller.DisplayFull(TeacherFullName.getText());
        teacherprofilecontroller.ShowGradeHistory();
        System.out.println(TeacherFullName.getText());
        Scene scene = new Scene(root,600,400);
        Stage stage=(Stage) ( (Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    void submit(ActionEvent event) throws Exception{
        Boolean flag=Boolean.FALSE;
        try{

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/Rating_system","root","Trustclosests04");
            Statement stmt=con.createStatement();
            ResultSet rs=stmt.executeQuery("select * from Students");
            while(rs.next()) {
                String user=rs.getString("Name");
                String pass=rs.getString("Surname");
                if (user.equals(StudentName.getText()) && pass.equals((StudentSurname.getText()))) {
                    flag=Boolean.TRUE;
                    break;
                }
            }

            if (flag) {
                ErrorField.setText("");
                rs=stmt.executeQuery("select*from Subjects");
                String S = SubjectField.getText();
                Boolean flagS=Boolean.FALSE;
                while (rs.next()){
                    if (S.equals(rs.getString("SubjectName"))){
                        flagS=Boolean.TRUE;
                        break;
                    }
                }
                if (flagS){
                    ErrorField3.setText("");
                    if (!Grade1.getValue().equals("Not selected") && !Grade2.getValue().equals("Not selected") && !Grade3.getValue().equals("Not selected") && !Grade4.getValue().equals("Not selected") && !Grade5.getValue().equals("Not selected")) {
                        int G1 = Integer.parseInt(Grade1.getValue());
                        int G2 = Integer.parseInt(Grade2.getValue());
                        int G3 = Integer.parseInt(Grade3.getValue());
                        int G4 = Integer.parseInt(Grade4.getValue());
                        int G5 = Integer.parseInt(Grade5.getValue());
                        String Stu = StudentName.getText() + " " + StudentSurname.getText();
                        String T = TeacherFullName.getText();
                        stmt.executeUpdate("insert into Grades(Teacher,Subject,Student,Grade1,Grade2,Grade3,Grade4,Grade5)values ('"+ T +"','"+ S+ "','"+ Stu+ "', '"+ G1 +"','"+ G2 +"','"+ G3 +"','"+ G4 +"','"+ G5 +"');");
                        FXMLLoader loader=new FXMLLoader(getClass().getResource("TeacherProfile.fxml"));
                        Parent root;
                        root = loader.load();
                        TeacherProfileController teacherprofilecontroller=loader.getController();
                        teacherprofilecontroller.DisplayFull(TeacherFullName.getText());
                        teacherprofilecontroller.ShowGradeHistory();
                        Scene scene = new Scene(root,600,400);
                        Stage stage=(Stage) ( (Node) event.getSource()).getScene().getWindow();
                        stage.setScene(scene);
                        stage.show();
                    } else {
                        ErrorField2.setText("Please fill in all the grades");
                    }
                }
                else
                {

                    ErrorField3.setText("Please input a valid Subject name");
                }
            }
            else
            {
                ErrorField.setText("Student not found");
            }
        } catch(Exception e){
            System.out.println("Exception");
        }
    }
    @FXML
    void sendFullname(String s){
        TeacherFullName.setText(s);
    }
}
// lav txa Vahan