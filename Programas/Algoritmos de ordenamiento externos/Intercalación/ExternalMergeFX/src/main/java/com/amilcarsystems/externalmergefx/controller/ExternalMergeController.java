package com.amilcarsystems.externalmergefx.controller;

import com.amilcarsystems.externalmergefx.entity.FileManager;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.util.*;

public class ExternalMergeController {

    @FXML
    private TextField txtNumbers;

    @FXML
    private TextArea txtResult;

    @FXML
    private void onProcess() {

        try {
            String[] input = txtNumbers.getText().split(",");
            List<Integer> numbers = new ArrayList<>();

            for (String s : input) {
                numbers.add(Integer.parseInt(s.trim()));
            }

            // Dividir en dos archivos (simulación de memoria externa)
            List<Integer> part1 = numbers.subList(0, numbers.size() / 2);
            List<Integer> part2 = numbers.subList(numbers.size() / 2, numbers.size());

            Collections.sort(part1);
            Collections.sort(part2);

            FileManager.writeToFile("file1.txt", part1);
            FileManager.writeToFile("file2.txt", part2);

            List<Integer> fileA = FileManager.readFromFile("file1.txt");
            List<Integer> fileB = FileManager.readFromFile("file2.txt");

            List<Integer> merged = merge(fileA, fileB);

            FileManager.writeToFile("merged.txt", merged);

            txtResult.setText("Archivo final (merged.txt):\n" + merged.toString());

        } catch (Exception e) {
            txtResult.setText("❌ Error: Revisa los datos");
        }
    }

    private List<Integer> merge(List<Integer> a, List<Integer> b) {

        List<Integer> result = new ArrayList<>();

        int i = 0, j = 0;

        while (i < a.size() && j < b.size()) {
            if (a.get(i) <= b.get(j)) {
                result.add(a.get(i));
                i++;
            } else {
                result.add(b.get(j));
                j++;
            }
        }

        while (i < a.size()) {
            result.add(a.get(i));
            i++;
        }

        while (j < b.size()) {
            result.add(b.get(j));
            j++;
        }

        return result;
    }
}
