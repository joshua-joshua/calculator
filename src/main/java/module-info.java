module com.example.demofxx {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.demofxx to javafx.fxml;
    exports com.example.demofxx;
}