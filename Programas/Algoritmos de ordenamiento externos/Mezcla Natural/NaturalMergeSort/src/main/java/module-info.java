module com.amilcarsystems.naturalmergesort {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.amilcarsystems.naturalmergesort to javafx.fxml;
    exports com.amilcarsystems.naturalmergesort;
    exports com.amilcarsystems.naturalmergesort.controller;
    opens com.amilcarsystems.naturalmergesort.controller to javafx.fxml;
}