module com.amilcarsystems.tournamentmergesort {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.amilcarsystems.tournamentmergesort to javafx.fxml;
    exports com.amilcarsystems.tournamentmergesort;
    exports com.amilcarsystems.tournamentmergesort.controller;
    opens com.amilcarsystems.tournamentmergesort.controller to javafx.fxml;
}