module com.amilcarsystems.insertlab {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;
    requires java.desktop;

    opens com.amilcarsystems.insertlab to javafx.fxml;
    exports com.amilcarsystems.insertlab;
    exports com.amilcarsystems.insertlab.controller;
    opens com.amilcarsystems.insertlab.controller to javafx.fxml;
}