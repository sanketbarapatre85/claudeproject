module org.example.cluade_project_demo {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.cluade_project_demo to javafx.fxml;
    exports org.example.cluade_project_demo;
}