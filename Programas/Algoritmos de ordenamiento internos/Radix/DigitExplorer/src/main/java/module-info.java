module com.amilcarsystems.digitexplorer {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.amilcarsystems.digitexplorer to javafx.fxml;
    exports com.amilcarsystems.digitexplorer;
    exports com.amilcarsystems.digitexplorer.controller;
    opens com.amilcarsystems.digitexplorer.controller to javafx.fxml;
}