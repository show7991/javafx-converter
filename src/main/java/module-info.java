module com.act.converter {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;

    opens com.act.converter to javafx.fxml;
    exports com.act.converter;
}