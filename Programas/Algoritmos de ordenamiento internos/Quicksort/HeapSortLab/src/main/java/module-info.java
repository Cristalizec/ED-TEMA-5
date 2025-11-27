module com.amilcarsystems.heapsortlab {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.amilcarsystems.heapsortlab to javafx.fxml;
    exports com.amilcarsystems.heapsortlab;
    exports com.amilcarsystems.heapsortlab.controller;
    opens com.amilcarsystems.heapsortlab.controller to javafx.fxml;
}