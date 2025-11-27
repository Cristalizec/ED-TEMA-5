module com.amilcarsystems.galaxysortfx {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.amilcarsystems.galaxysortfx to javafx.fxml;
    exports com.amilcarsystems.galaxysortfx;
    exports com.amilcarsystems.galaxysortfx.controller;
    opens com.amilcarsystems.galaxysortfx.controller to javafx.fxml;
}