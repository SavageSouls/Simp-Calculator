module com.example.simplecalculator13a {
    requires javafx.controls;
    requires javafx.fxml;
    requires junit;


    opens com.example.simplecalculator13a to javafx.fxml;
    exports com.example.simplecalculator13a;
}