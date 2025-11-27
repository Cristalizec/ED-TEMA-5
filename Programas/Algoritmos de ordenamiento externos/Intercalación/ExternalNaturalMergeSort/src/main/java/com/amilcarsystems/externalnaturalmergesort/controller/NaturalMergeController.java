package com.amilcarsystems.externalnaturalmergesort.controller;

import com.amilcarsystems.externalnaturalmergesort.entity.NaturalFileManager;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.File;
import java.util.*;

public class NaturalMergeController {

    @FXML
    private TextArea inputArea;

    @FXML
    private TextArea outputArea;

    @FXML
    private Button btnMerge;

    @FXML
    void startNaturalMerge() {
        try {
            List<Integer> numbers = parseInput(inputArea.getText());

            File mainFile = NaturalFileManager.createMainFile(numbers);

            List<List<Integer>> runs = NaturalFileManager.detectRuns(mainFile);

            while (runs.size() > 1) {
                List<List<Integer>> newRuns = new ArrayList<>();

                for (int i = 0; i < runs.size(); i += 2) {
                    if (i + 1 < runs.size()) {
                        newRuns.add(
                                NaturalFileManager.mergeRuns(runs.get(i), runs.get(i + 1))
                        );
                    } else {
                        newRuns.add(runs.get(i));
                    }
                }
                runs = newRuns;
            }

            outputArea.setText(runs.get(0).toString());

        } catch (Exception e) {
            outputArea.setText("ERROR: " + e.getMessage());
        }
    }

    private List<Integer> parseInput(String input) {
        List<Integer> list = new ArrayList<>();
        for (String number : input.split(",")) {
            list.add(Integer.parseInt(number.trim()));
        }
        return list;
    }
}
