package com.amilcarsystems.tournamentmergesort.controller;

import com.amilcarsystems.tournamentmergesort.entity.ExternalFileManager;
import com.amilcarsystems.tournamentmergesort.entity.TournamentNode;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.*;
import java.util.*;

public class TournamentMergeController {

    @FXML
    private TextArea inputArea;

    @FXML
    private TextArea outputArea;

    @FXML
    private Button btnStart;

    @FXML
    void startTournamentMerge() {
        try {
            String input = inputArea.getText();
            List<Integer> numbers = parseInput(input);

            // Crear archivos ordenados
            ExternalFileManager.createChunkFiles(numbers);

            List<BufferedReader> readers = new ArrayList<>();
            int index = 0;

            while (true) {
                try {
                    readers.add(ExternalFileManager.getReader(index));
                    index++;
                } catch (FileNotFoundException e) {
                    break;
                }
            }

            PriorityQueue<TournamentNode> queue = new PriorityQueue<>(
                    Comparator.comparingInt(n -> n.value)
            );

            for (int i = 0; i < readers.size(); i++) {
                String line = readers.get(i).readLine();
                if (line != null) {
                    queue.add(new TournamentNode(Integer.parseInt(line.trim()), i));
                }
            }

            StringBuilder result = new StringBuilder();

            while (!queue.isEmpty()) {
                TournamentNode node = queue.poll();
                result.append(node.value).append(" ");

                String next = readers.get(node.fileIndex).readLine();
                if (next != null) {
                    queue.add(new TournamentNode(Integer.parseInt(next.trim()), node.fileIndex));
                }
            }

            outputArea.setText(result.toString());

            for (BufferedReader r : readers) {
                r.close();
            }

        } catch (Exception e) {
            outputArea.setText("ERROR: " + e.getMessage());
        }
    }

    private List<Integer> parseInput(String input) {
        List<Integer> list = new ArrayList<>();
        String[] parts = input.split(",");

        for (String p : parts) {
            list.add(Integer.parseInt(p.trim()));
        }
        return list;
    }

}