module com.amilcarsystems.battleheapsortfx {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.amilcarsystems.battleheapsortfx to javafx.fxml;
    exports com.amilcarsystems.battleheapsortfx;
    exports com.amilcarsystems.battleheapsortfx.controller;
    opens com.amilcarsystems.battleheapsortfx.controller to javafx.fxml;
}