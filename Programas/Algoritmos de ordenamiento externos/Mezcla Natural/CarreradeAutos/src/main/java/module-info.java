module com.amilcarsystems.carreradeautos {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.amilcarsystems.carreradeautos to javafx.fxml;
    exports com.amilcarsystems.carreradeautos;
    exports com.amilcarsystems.carreradeautos.controller;
    opens com.amilcarsystems.carreradeautos.controller to javafx.fxml;
}