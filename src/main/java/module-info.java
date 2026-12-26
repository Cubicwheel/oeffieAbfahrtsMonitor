module org.example.busuhrserver {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.net.http;
    requires com.fasterxml.jackson.databind;

    opens org.example.busuhrserver to javafx.fxml;
    exports org.example.busuhrserver;
}