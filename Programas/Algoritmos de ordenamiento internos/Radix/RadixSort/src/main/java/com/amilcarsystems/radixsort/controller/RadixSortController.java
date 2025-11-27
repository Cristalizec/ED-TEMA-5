package com.amilcarsystems.radixsort.controller;

import com.amilcarsystems.radixsort.entity.RadixSorter;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;

public class RadixSortController {

    @FXML
    private TextArea inputArea;

    @FXML
    private TextArea outputArea;

    @FXML
    private Button sortButton;

    // Evento del botón "Sort"
    @FXML
    private void onSortClicked() {
        try {
            String inputText = inputArea.getText();
            int[] numbers = RadixSorter.stringToArray(inputText);

            RadixSorter.radixSort(numbers);

            outputArea.setText(RadixSorter.arrayToString(numbers));

        } catch (NumberFormatException e) {
            showAlert("Error", "Ingresa solo números enteros separados por espacios.");
        }
    }

    // Muestra alertas de error
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
