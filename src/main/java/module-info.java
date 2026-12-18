module com.example.javafx_automycka_projekty {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.javafx_automycka_projekty to javafx.fxml;
    exports com.example.javafx_automycka_projekty;
}