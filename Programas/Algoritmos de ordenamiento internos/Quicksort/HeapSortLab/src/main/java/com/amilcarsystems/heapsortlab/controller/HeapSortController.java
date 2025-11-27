package com.amilcarsystems.heapsortlab.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class HeapSortController {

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

        heapSort(array);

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

    // HEAP SORT
    private void heapSort(int[] arr) {

        int n = arr.length;

        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }

        for (int i = n - 1; i > 0; i--) {

            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            heapify(arr, i, 0);
        }
    }

    private void heapify(int[] arr, int n, int i) {

        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n && arr[left] > arr[largest])
            largest = left;

        if (right < n && arr[right] > arr[largest])
            largest = right;

        if (largest != i) {

            int swap = arr[i];
            arr[i] = arr[largest];
            arr[largest] = swap;

            heapify(arr, n, largest);
        }
    }
}
