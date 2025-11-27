module com.amilcarsystems.quicksortlab {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.amilcarsystems.quicksortlab to javafx.fxml;
    exports com.amilcarsystems.quicksortlab;
    exports com.amilcarsystems.quicksortlab.controller;
    opens com.amilcarsystems.quicksortlab.controller to javafx.fxml;
}