module com.example.csit228g12 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.csit228g12 to javafx.fxml;
    exports com.example.csit228g12;
}