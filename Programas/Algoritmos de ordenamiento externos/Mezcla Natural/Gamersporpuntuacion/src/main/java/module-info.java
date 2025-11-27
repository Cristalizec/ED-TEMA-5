module com.amilcarsystems.gamersporpuntuacion {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.amilcarsystems.gamersporpuntuacion to javafx.fxml;
    exports com.amilcarsystems.gamersporpuntuacion;
    exports com.amilcarsystems.gamersporpuntuacion.controller;
    opens com.amilcarsystems.gamersporpuntuacion.controller to javafx.fxml;
}