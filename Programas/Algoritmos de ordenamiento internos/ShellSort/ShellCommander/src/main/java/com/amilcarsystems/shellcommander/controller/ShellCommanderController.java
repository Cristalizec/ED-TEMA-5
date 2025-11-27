package com.amilcarsystems.shellcommander.controller;

import com.amilcarsystems.shellcommander.entity.ShellCommander;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class ShellCommanderController {

    @FXML
    private TextField txtNumbers;

    @FXML
    private TextArea txtResult;

    @FXML
    private Button btnSort;

    @FXML
    private Button btnClear;

    @FXML
    void onSort() {
        try {
            if (txtNumbers.getText().isEmpty()) {
                showAlert("Warning", "Enter numbers separated by commas.");
                return;
            }

            int[] numbers = ShellCommander.parse(txtNumbers.getText());
            int[] sorted = ShellCommander.shellSort(numbers);

            txtResult.setText("Sorted (Shell Sort):\n" + ShellCommander.toString(sorted));

        } catch (Exception e) {
            showAlert("Error", "Invalid input. Use only numbers separated by commas.");
        }
    }

    @FXML
    void onClear() {
        txtNumbers.clear();
        txtResult.clear();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}