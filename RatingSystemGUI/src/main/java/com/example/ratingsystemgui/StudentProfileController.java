package com.example.ratingsystemgui;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.sql.*;
import java.util.Objects;

public class StudentProfileController {

    public class Grade{
        private int ID;
        private String TeacherName;
        private String Subject;
        private String ClassG;
        private int Grade1;
        private int Grade2;
        private int Grade3;
        private int Grade4;
        private int Grade5;

        public String getTeacherName() {
            return TeacherName;
        }

        public void setTeacherName(String teacherName) {
            TeacherName = teacherName;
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

        public Grade(int ID, String teachername, String subject, int grade1, int grade2, int grade3, int grade4, int grade5) {
            this.ID = ID;
            this.TeacherName=teachername;
            this.Subject = subject;
            this.Grade1 = grade1;
            this.Grade2 = grade2;
            this.Grade3 = grade3;
            this.Grade4 = grade4;
            this.Grade5 = grade5;
        }
    }

    public ObservableList<Grade> getDataGrade(){
        ObservableList<Grade> list= FXCollections.observableArrayList();
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/Rating_system","root","Trustclosests04");
            String T;
            T=FullName.getText();
            Statement stmt1=con.createStatement();
            ResultSet rs = stmt1.executeQuery("select*from Grades where Student='"+ T +"';");
            int Count = 1;

            while (rs.next()){
                System.out.println(rs.getString("Teacher"));
                Grade ab= new Grade(Count,rs.getString("Teacher"),rs.getString("Subject"),rs.getInt("Grade1"),rs.getInt("Grade2"),rs.getInt("Grade3"),rs.getInt("Grade4"),rs.getInt("Grade5"));
                list.add(ab);
                Count++;
            }

        } catch (SQLException | ClassNotFoundException throwables) {
            throwables.printStackTrace();
        }

        return list;
    }

    @FXML
    private PasswordField passw;

    @FXML
    private TextField user;

    @FXML
    private TableColumn<Grade, Integer> Grade1col;

    @FXML
    private TableColumn<Grade, Integer> Grade2col;

    @FXML
    private TableColumn<Grade, Integer> Grade3col;

    @FXML
    private TableColumn<Grade, Integer> Grade4col;

    @FXML
    private TableColumn<Grade, Integer> Grade5col;

    @FXML
    private TableColumn<Grade, Integer> GradeIDcol;

    @FXML
    private TableView<Grade> StudentGradesTable;

    @FXML
    private TableColumn<Grade, String> Subjectcol;

    @FXML
    private TableColumn<Grade, String> TeacherNamecol;

    @FXML
    private Label FullName;

    @FXML
    private Button GradesButton;

    @FXML
    private Button ProfileButton;

    @FXML
    private Button LogoutButton;

    @FXML
    private Button Submit;

    @FXML
    private PasswordField Oldpass;

    @FXML
    private PasswordField Newpass;

    @FXML
    private TextField Newuser;

    @FXML
    private PasswordField RepNewpass;

    @FXML
    private Label Message;

    @FXML
    public void GoGrades(ActionEvent event) throws Exception {
        FXMLLoader loader=new FXMLLoader(getClass().getResource("Gradespage.fxml"));
        Parent root;
        root = loader.load();
        StudentProfileController studentprofilecontroller=loader.getController();
        String Fullname= FullName.getText();
        studentprofilecontroller.DisplayFullname(Fullname);
        studentprofilecontroller.ShowGradeHistory();
        Scene scene = new Scene(root,600,400);
        Stage stage=(Stage) ( (Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    public void GoProfile(ActionEvent event) throws Exception {
        FXMLLoader loader=new FXMLLoader(getClass().getResource("StudentProfile.fxml"));
        Parent root;
        root = loader.load();
        StudentProfileController studentprofilecontroller=loader.getController();
        String Fullname= FullName.getText();
        studentprofilecontroller.DisplayFullname(Fullname);
        Scene scene = new Scene(root,600,400);
        Stage stage=(Stage) ( (Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    public void Logout(ActionEvent event) throws Exception {
        Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("StudentLogin.fxml")));
        Scene scene = new Scene(root, 600, 400);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }
    @FXML
    public void uspass(String pass){
        passw.setText(pass);
    }

    @FXML
    public void ChangeUserPass(ActionEvent event) throws Exception{
        String p=passw.getText();
        if (p.equals(Oldpass.getText())){
            Message.setText("");
            System.out.println("No");
            Newpass.setDisable(false);
            Newuser.setDisable(false);
            RepNewpass.setDisable(false);
            Submit.setVisible(true);
        }
        else{
            Message.setText("Entered Old password is incorrect");
            Message.setStyle("-fx-text-fill: #FF0000;");
        }
    }

    @FXML
    public void Sub(ActionEvent event) throws Exception{

        if (Newpass.getText().equals("")||Newuser.getText().equals("")){
            Message.setText("Please fill in all the fields");
            return;
        }
        if (Newpass.getText().equals(RepNewpass.getText())){
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/Rating_system", "root", "Trustclosests04");
                Statement stmt = con.createStatement();

                ResultSet sr=stmt.executeQuery("select*from UserpassS Inner join Students where Students.userpassID=userpassS.ID;");
                while (sr.next()){
                    if (sr.getString("username").equals(Newuser.getText())&& !FullName.getText().equals(sr.getString("name")+" "+sr.getString("surname"))){
                        Message.setText("Username already exists");
                        System.out.println(sr.getString("name")+" "+sr.getString("surname"));
                        System.out.println(FullName.getText());
                        return;
                    }
                }
                ResultSet rs=stmt.executeQuery("select Students.studentID,Students.name, Students.surname,UserpassS.ID, UserpassS.username,UserpassS.pass\n" +
                        "from Students\n" +
                        "Inner join UserpassS\n" +
                        "on Students.userpassID=userpassS.ID;");
                while (rs.next()){
                    System.out.println(FullName.getText());
                    if (FullName.getText().equals(rs.getString("name")+" "+rs.getString("surname"))){
                        Statement up = con.createStatement();
                        //System.out.println(Newuser.getText()+" "+Newpass.getText()+" "+rs.getString("ID"));
                        up.executeUpdate("Update userpassS Set userpassS.username='"+ Newuser.getText() +"', userpassS.pass='"+ Newpass.getText() +"' Where userpassS.ID='"+ rs.getString("ID") +"';");
                        break;
                    }
                }
                passw.setText(Newpass.getText());
                Newuser.setText("");
                Newpass.setText("");
                RepNewpass.setText("");
                Oldpass.setText("");
                Newpass.setDisable(true);
                Newuser.setDisable(true);
                RepNewpass.setDisable(true);
                Submit.setVisible(false);
                Message.setText("Your password was successfully changed");

                Message.setStyle("-fx-text-fill: #008000;");

            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            } catch (SQLException throwables) {
                throwables.printStackTrace();
            }
        }
    }

    @FXML
    public void DisplayFullname(String Fname){
        FullName.setText("*Student name*");
    }

    @FXML
    public void ShowGradeHistory() {

        //IDcol.setCellValueFactory(new PropertyValueFactory<>("ID"));
        GradeIDcol.setCellValueFactory(new PropertyValueFactory<>("ID"));
        TeacherNamecol.setCellValueFactory(new PropertyValueFactory<>("TeacherName"));
        Subjectcol.setCellValueFactory(new PropertyValueFactory<>("Subject"));
        Grade1col.setCellValueFactory(new PropertyValueFactory<>("Grade1"));
        Grade2col.setCellValueFactory(new PropertyValueFactory<>("Grade2"));
        Grade3col.setCellValueFactory(new PropertyValueFactory<>("Grade3"));
        Grade4col.setCellValueFactory(new PropertyValueFactory<>("Grade4"));
        Grade5col.setCellValueFactory(new PropertyValueFactory<>("Grade5"));
        StudentGradesTable.setItems(getDataGrade());
        System.out.println("het");
    }

}