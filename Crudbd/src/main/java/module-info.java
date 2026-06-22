module com.example.crudbd {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.crudbd to javafx.fxml;
    exports com.example.crudbd;
}