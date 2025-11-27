module com.amilcarsystems.soundsortfx {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;
    requires java.desktop;

    opens com.amilcarsystems.soundsortfx to javafx.fxml;
    exports com.amilcarsystems.soundsortfx;
    exports com.amilcarsystems.soundsortfx.controller;
    opens com.amilcarsystems.soundsortfx.controller to javafx.fxml;
}