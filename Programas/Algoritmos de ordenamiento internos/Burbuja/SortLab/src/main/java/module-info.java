module com.amilcarsystems.sortlab {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.amilcarsystems.sortlab to javafx.fxml;
    exports com.amilcarsystems.sortlab;
    exports com.amilcarsystems.sortlab.controller;
    opens com.amilcarsystems.sortlab.controller to javafx.fxml;
}