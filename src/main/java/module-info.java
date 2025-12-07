module com.example.demoestudiantefx {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.demoestudiantefx to javafx.fxml;
    exports com.example.demoestudiantefx;
}