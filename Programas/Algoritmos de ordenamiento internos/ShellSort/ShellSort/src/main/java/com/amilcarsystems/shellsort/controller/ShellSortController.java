package com.amilcarsystems.shellsort.controller;

import com.amilcarsystems.shellsort.entity.ShellSorter;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;

public class ShellSortController {

    @FXML
    private TextArea inputArea;

    @FXML
    private TextArea outputArea;

    @FXML
    private Button sortButton;

    // Método ejecutado al presionar el botón "Sort"
    @FXML
    private void onSortClicked() {
        try {
            // Leer y convertir los números ingresados
            String inputText = inputArea.getText();
            int[] numbers = ShellSorter.stringToArray(inputText);

            // Ordenar usando ShellSort
            ShellSorter.shellSort(numbers);

            // Mostrar resultado
            outputArea.setText(ShellSorter.arrayToString(numbers));

        } catch (NumberFormatException e) {
            showAlert("Error", "Asegúrate de ingresar solo números separados por espacios.");
        }
    }

    // Método auxiliar para mostrar mensajes
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}

