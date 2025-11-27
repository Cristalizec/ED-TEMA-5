module com.amilcarsystems.externalnaturalmergesort {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.amilcarsystems.externalnaturalmergesort to javafx.fxml;
    exports com.amilcarsystems.externalnaturalmergesort;
    exports com.amilcarsystems.externalnaturalmergesort.controller;
    opens com.amilcarsystems.externalnaturalmergesort.controller to javafx.fxml;
}