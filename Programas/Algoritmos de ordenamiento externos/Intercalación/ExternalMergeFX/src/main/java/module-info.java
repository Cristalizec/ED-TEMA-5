module com.amilcarsystems.externalmergefx {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.amilcarsystems.externalmergefx to javafx.fxml;
    exports com.amilcarsystems.externalmergefx;
    exports com.amilcarsystems.externalmergefx.controller;
    opens com.amilcarsystems.externalmergefx.controller to javafx.fxml;
}