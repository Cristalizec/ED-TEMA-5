package com.amilcarsystems.quicksortlab.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class QuickSortController {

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

        quickSort(array, 0, array.length - 1);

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

    // QUICK SORT
    private void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);

            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    private int partition(int[] arr, int low, int high) {

        int pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;

                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }
}
