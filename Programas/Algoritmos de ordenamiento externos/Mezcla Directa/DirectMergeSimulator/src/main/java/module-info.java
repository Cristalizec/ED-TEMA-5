module com.amilcarsystems.directmergesimulator {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.amilcarsystems.directmergesimulator to javafx.fxml;
    exports com.amilcarsystems.directmergesimulator;
    exports com.amilcarsystems.directmergesimulator.controller;
    opens com.amilcarsystems.directmergesimulator.controller to javafx.fxml;
}