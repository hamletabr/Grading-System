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
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.net.URL;
import java.sql.*;
import java.util.Objects;
import java.util.ResourceBundle;

public class TeacherProfileController {

    public class Grade{
        private int ID;
        private String StudentName;
        private String Subject;
        private String ClassG;
        private int Grade1;
        private int Grade2;
        private int Grade3;
        private int Grade4;
        private int Grade5;

        public String getStudentName(){
            return StudentName;
        }

        public String getSubject() {
            return Subject;
        }

        public String getClassG() {
            return ClassG;
        }

        public int getGrade1() {
            return Grade1;
        }

        public int getGrade2() {
            return Grade2;
        }

        public int getGrade3() {
            return Grade3;
        }

        public int getGrade4() {
            return Grade4;
        }

        public int getGrade5() {
            return Grade5;
        }

        public int getID() {
            return ID;
        }

        public void setID(int ID) {
            this.ID = ID;
        }

        public void setStudentName(String studentName) {
            StudentName = studentName;
        }

        public void setSubject(String subject) {
            Subject = subject;
        }

        public void setClassG(String classG) {
            ClassG = classG;
        }

        public void setGrade1(int grade1) {
            Grade1 = grade1;
        }

        public void setGrade2(int grade2) {
            Grade2 = grade2;
        }

        public void setGrade3(int grade3) {
            Grade3 = grade3;
        }

        public void setGrade4(int grade4) {
            Grade4 = grade4;
        }

        public void setGrade5(int grade5) {
            Grade5 = grade5;
        }

        public Grade(int ID, String studentName, String subject, String classG, int grade1, int grade2, int grade3, int grade4, int grade5) {
            this.ID = ID;
            this.StudentName = studentName;
            this.Subject = subject;
            this.ClassG = classG;
            this.Grade1 = grade1;
            this.Grade2 = grade2;
            this.Grade3 = grade3;
            this.Grade4 = grade4;
            this.Grade5 = grade5;
        }
    }

    public ObservableList<Grade> getDataGrade(){
        ObservableList<Grade> list=FXCollections.observableArrayList();
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/Rating_system","root","Trustclosests04");

            String T;
            T=TeacherFullName.getText();
            System.out.println(T);
            Statement stmt1=con.createStatement();
            Statement stmt2=con.createStatement();
            ResultSet rs = stmt1.executeQuery("select*from Grades;");
            int Count = 1;
            while (rs.next()){
                String[] a=rs.getString("Student").split(" ");

                String n=a[0];
                String s=a[1];
                System.out.println(n+" "+s);
                ResultSet c=stmt2.executeQuery("select*from Students where name='"+ n +"' and Surname='"+ s +"';");
                c.next();
                String sec=c.getString("class");
                Grade ab=new Grade(Count,n+" "+s,rs.getString("Subject"),sec,rs.getInt("Grade1"),rs.getInt("Grade2"),rs.getInt("Grade3"),rs.getInt("Grade4"),rs.getInt("Grade5")) ;
                list.add(ab);
                Count++;
            }

        } catch (SQLException | ClassNotFoundException throwables) {
            throwables.printStackTrace();
        }

        return list;
    }

    @FXML
    private Label TeacherFullName;

    @FXML
    private Button GradeButton;

    @FXML
    private TableView<Grade> TeacherGradeHistory;

    @FXML
    private TableColumn<Grade,Integer> IDcol;

    @FXML
    private TableColumn<Grade,String> StudentNamecolumn;

    @FXML
    private TableColumn<Grade,String> Subjectcolumn;

    @FXML
    private TableColumn<Grade,String> Classcolumn;

    @FXML
    private TableColumn<Grade,Integer> Grade1column;

    @FXML
    private TableColumn<Grade,Integer> Grade2column;

    @FXML
    private TableColumn<Grade,Integer> Grade3column;

    @FXML
    private TableColumn<Grade,Integer> Grade4column;

    @FXML
    private TableColumn<Grade,Integer> Grade5column;

    @FXML
    public void Logout(ActionEvent event) throws Exception {
        Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("TeacherLogin.fxml")));
        Scene scene = new Scene(root,600,400);
        Stage stage=(Stage) ( (Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    public void GoGrading(ActionEvent event) throws Exception{
        FXMLLoader loader=new FXMLLoader(getClass().getResource("AddGrades.fxml"));
        Parent root;
        root = loader.load();
       // System.out.println("no2");
        AddGradesController addgradescontroller=loader.getController();
        addgradescontroller.sendFullname(TeacherFullName.getText());
        Scene scene = new Scene(root,600,400);
        Stage stage=(Stage) ( (Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }


    @FXML
    public void DisplayFull(String Tea){
        TeacherFullName.setText(Tea);

    }

    @FXML
    public void ShowGradeHistory() {
        IDcol.setCellValueFactory(new PropertyValueFactory<>("ID"));
        StudentNamecolumn.setCellValueFactory(new PropertyValueFactory<>("StudentName"));
        Subjectcolumn.setCellValueFactory(new PropertyValueFactory<>("Subject"));
        Classcolumn.setCellValueFactory(new PropertyValueFactory<>("ClassG"));
        Grade1column.setCellValueFactory(new PropertyValueFactory<>("Grade1"));
        Grade2column.setCellValueFactory(new PropertyValueFactory<>("Grade2"));
        Grade3column.setCellValueFactory(new PropertyValueFactory<>("Grade3"));
        Grade4column.setCellValueFactory(new PropertyValueFactory<>("Grade4"));
        Grade5column.setCellValueFactory(new PropertyValueFactory<>("Grade5"));
        TeacherGradeHistory.setItems(getDataGrade());

    }
}
