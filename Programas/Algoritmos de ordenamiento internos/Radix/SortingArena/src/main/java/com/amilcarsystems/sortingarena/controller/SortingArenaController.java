package com.amilcarsystems.sortingarena.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SortingArenaController {

    @FXML
    private TextArea txtArena;

    @FXML
    private Label lblStatus;

    private int[] numbers;

    @FXML
    void generateArena(ActionEvent event) {
        Random random = new Random();
        numbers = new int[10];

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = random.nextInt(900) + 100; // 3 digits
        }

        showArena("Unsorted numbers loaded into the arena:");
        lblStatus.setText("Ready to fight!");
    }

    @FXML
    void startRadixBattle(ActionEvent event) {
        if (numbers == null) {
            lblStatus.setText("First generate numbers!");
            return;
        }

        radixSort(numbers);

        showArena("Final Result (Sorted):");
        lblStatus.setText("Radix Sort Wins the Battle!");
    }

    // RADIX SORT
    private void radixSort(int[] arr) {
        int max = getMax(arr);

        for (int exp = 1; max / exp > 0; exp *= 10) {
            countSort(arr, exp);
            showArena("After sorting by exponent " + exp + ":");
        }
    }

    // COUNT SORT used by Radix
    private void countSort(int[] arr, int exp) {
        int n = arr.length;
        int[] output = new int[n];
        int[] count = new int[10];

        for (int i = 0; i < n; i++) {
            count[(arr[i] / exp) % 10]++;
        }

        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }

        for (int i = n - 1; i >= 0; i--) {
            int index = (arr[i] / exp) % 10;
            output[count[index] - 1] = arr[i];
            count[index]--;
        }

        System.arraycopy(output, 0, arr, 0, n);
    }

    private int getMax(int[] arr) {
        int max = arr[0];
        for (int value : arr) {
            if (value > max) {
                max = value;
            }
        }
        return max;
    }

    private void showArena(String title) {
        StringBuilder builder = new StringBuilder();
        builder.append(title).append("\n\n");

        for (int num : numbers) {
            builder.append("[ ").append(num).append(" ] ");
        }

        builder.append("\n---------------------------\n");
        txtArena.appendText(builder.toString());
    }
}
