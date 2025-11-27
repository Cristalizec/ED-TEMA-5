module com.amilcarsystems.shellsort {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.amilcarsystems.shellsort to javafx.fxml;
    exports com.amilcarsystems.shellsort;
    exports com.amilcarsystems.shellsort.controller;
    opens com.amilcarsystems.shellsort.controller to javafx.fxml;
}