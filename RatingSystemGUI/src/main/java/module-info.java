module com.example.ratingsystemgui {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.example.ratingsystemgui to javafx.fxml;
    exports com.example.ratingsystemgui;
}