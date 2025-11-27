module com.amilcarsystems.shellcommander {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.amilcarsystems.shellcommander to javafx.fxml;
    exports com.amilcarsystems.shellcommander;
    exports com.amilcarsystems.shellcommander.controller;
    opens com.amilcarsystems.shellcommander.controller to javafx.fxml;
}