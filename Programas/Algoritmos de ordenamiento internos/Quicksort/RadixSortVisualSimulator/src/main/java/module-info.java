module com.amilcarsystems.radixsortvisualsimulator {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.amilcarsystems.radixsortvisualsimulator to javafx.fxml;
    exports com.amilcarsystems.radixsortvisualsimulator;
    exports com.amilcarsystems.radixsortvisualsimulator.controller;
    opens com.amilcarsystems.radixsortvisualsimulator.controller to javafx.fxml;
}