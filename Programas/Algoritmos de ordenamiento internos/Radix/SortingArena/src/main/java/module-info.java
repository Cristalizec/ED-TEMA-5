module com.amilcarsystems.sortingarena {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.amilcarsystems.sortingarena to javafx.fxml;
    exports com.amilcarsystems.sortingarena;
    exports com.amilcarsystems.sortingarena.controller;
    opens com.amilcarsystems.sortingarena.controller to javafx.fxml;
}