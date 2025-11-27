module com.amilcarsystems.bubblesorter {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.amilcarsystems.bubblesorter to javafx.fxml;
    exports com.amilcarsystems.bubblesorter;
    exports com.amilcarsystems.bubblesorter.controller;
    opens com.amilcarsystems.bubblesorter.controller to javafx.fxml;
}