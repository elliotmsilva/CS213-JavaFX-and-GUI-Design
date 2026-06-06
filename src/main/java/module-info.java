module com.example.project_3javafx_gui {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires javafx.graphics;


    opens com.example.project_3javafx_gui to javafx.fxml;
    exports com.example.project_3javafx_gui;
    exports com.example.project_3javafx_gui.util;
    opens com.example.project_3javafx_gui.util to javafx.fxml;
    exports com.example.project_3javafx_gui.rental;
    opens com.example.project_3javafx_gui.rental to javafx.fxml;
}