module com.example.bikes {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.bikes to javafx.fxml;
    exports com.example.bikes;
}