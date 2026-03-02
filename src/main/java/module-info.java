module org.hashlearning.brocode {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens org.hashlearning.brocode to javafx.fxml;
    exports org.hashlearning.brocode;
}