package com.amilcarsystems.insertlab.controller;


import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class InsertionController {

    @FXML
    private TextField inputField;

    @FXML
    private TextArea resultArea;

    @FXML
    void onSort(ActionEvent event) {

        String input = inputField.getText();
        String[] parts = input.split(",");

        int[] array = new int[parts.length];

        for (int i = 0; i < parts.length; i++) {
            array[i] = Integer.parseInt(parts[i].trim());
        }

        // Insertion Sort Algorithm
        for (int i = 1; i < array.length; i++) {
            int key = array[i];
            int j = i - 1;

            while (j >= 0 && array[j] > key) {
                array[j + 1] = array[j];
                j--;
            }

            array[j + 1] = key;
        }

        StringBuilder result = new StringBuilder();

        for (int num : array) {
            result.append(num).append(" ");
        }

        resultArea.setText(result.toString());
    }

    @FXML
    void onClear(ActionEvent event) {
        inputField.clear();
        resultArea.clear();
    }
}