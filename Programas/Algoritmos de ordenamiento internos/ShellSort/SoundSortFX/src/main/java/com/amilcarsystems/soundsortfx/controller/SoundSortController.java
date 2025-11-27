package com.amilcarsystems.soundsortfx.controller;

import com.amilcarsystems.soundsortfx.entity.SoundEngine;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class SoundSortController {

    @FXML
    private TextField txtNumbers;

    @FXML
    private TextArea txtBefore;

    @FXML
    private TextArea txtAfter;

    @FXML
    private void onSort() {
        try {
            String[] values = txtNumbers.getText().split(",");

            int[] numbers = new int[values.length];

            for (int i = 0; i < values.length; i++) {
                numbers[i] = Integer.parseInt(values[i].trim());
            }

            txtBefore.setText(arrayToString(numbers));

            shellSortWithSound(numbers);

            txtAfter.setText(arrayToString(numbers));

        } catch (Exception e) {
            txtAfter.setText("❌ Error: verifica los números");
        }
    }

    private void shellSortWithSound(int[] arr) {

        int n = arr.length;

        for (int gap = n / 2; gap > 0; gap /= 2) {

            for (int i = gap; i < n; i++) {

                int temp = arr[i];
                int j = i;

                while (j >= gap && arr[j - gap] > temp) {
                    arr[j] = arr[j - gap];
                    j -= gap;

                    SoundEngine.playTone(arr[j]);
                }

                arr[j] = temp;
                SoundEngine.playTone(temp);
            }
        }
    }

    private String arrayToString(int[] arr) {
        StringBuilder sb = new StringBuilder();
        for (int n : arr) {
            sb.append(n).append("  ");
        }
        return sb.toString();
    }
}
