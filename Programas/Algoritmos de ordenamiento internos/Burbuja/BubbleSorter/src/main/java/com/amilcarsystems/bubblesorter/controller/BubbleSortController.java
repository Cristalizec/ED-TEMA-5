package com.amilcarsystems.bubblesorter.controller;


import com.amilcarsystems.bubblesorter.entity.BubbleSorter;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class BubbleSortController {

    @FXML
    private TextField txtNumbers;

    @FXML
    private TextArea txtResult;

    @FXML
    public void onSortClick() {
        try {
            // Leer los números separados por comas
            String input = txtNumbers.getText();
            String[] parts = input.split(",");
            int[] numbers = new int[parts.length];

            for (int i = 0; i < parts.length; i++) {
                numbers[i] = Integer.parseInt(parts[i].trim());
            }

            // Llamar al método burbuja
            BubbleSorter.bubbleSort(numbers);

            // Mostrar el resultado
            StringBuilder result = new StringBuilder();
            for (int num : numbers) {
                result.append(num).append(" ");
            }

            txtResult.setText("Ordenado: " + result);

        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error de entrada");
            alert.setHeaderText("Formato incorrecto");
            alert.setContentText("Por favor, ingresa los números separados por comas. Ejemplo: 5,3,8,1");
            alert.showAndWait();
        }
    }
}
