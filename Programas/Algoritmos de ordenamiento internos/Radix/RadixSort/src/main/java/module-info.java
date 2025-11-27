module com.amilcarsystems.radixsort {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.amilcarsystems.radixsort to javafx.fxml;
    exports com.amilcarsystems.radixsort;
    exports com.amilcarsystems.radixsort.controller;
    opens com.amilcarsystems.radixsort.controller to javafx.fxml;
}