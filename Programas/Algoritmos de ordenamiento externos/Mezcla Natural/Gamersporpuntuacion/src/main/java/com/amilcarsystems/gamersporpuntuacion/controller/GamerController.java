package com.amilcarsystems.gamersporpuntuacion.controller;

import com.amilcarsystems.gamersporpuntuacion.entity.Gamer;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GamerController {

    @FXML
    private TextField txtAmount;

    @FXML
    private ListView<String> listBefore;

    @FXML
    private ListView<String> listAfter;

    private List<Gamer> gamers = new ArrayList<>();

    private final String[] gamerNames = {
            "Shadow", "Ninja", "Rogue", "Ace", "Blaze",
            "Phantom", "Viper", "Falcon", "Titan", "Ghost"
    };

    @FXML
    private void generateGamers() {
        listBefore.getItems().clear();
        listAfter.getItems().clear();
        gamers.clear();

        int amount = Integer.parseInt(txtAmount.getText());
        Random random = new Random();

        for (int i = 0; i < amount; i++) {
            String name = gamerNames[random.nextInt(gamerNames.length)];
            int score = random.nextInt(1000); // puntuación entre 0 y 999
            Gamer gamer = new Gamer(name, score);
            gamers.add(gamer);
            listBefore.getItems().add(gamer.toString());
        }
    }

    @FXML
    private void sortGamers() {
        List<Gamer> sorted = externalMergeSort(gamers);
        listAfter.getItems().clear();
        for (Gamer gamer : sorted) {
            listAfter.getItems().add(gamer.toString());
        }
    }

    // ===================== EXTERNAL MERGE SORT SIMULATION =====================
    private List<Gamer> externalMergeSort(List<Gamer> list) {
        if (list.size() <= 1) return list;

        int mid = list.size() / 2;
        List<Gamer> left = externalMergeSort(new ArrayList<>(list.subList(0, mid)));
        List<Gamer> right = externalMergeSort(new ArrayList<>(list.subList(mid, list.size())));

        return merge(left, right);
    }

    private List<Gamer> merge(List<Gamer> left, List<Gamer> right) {
        List<Gamer> result = new ArrayList<>();
        int i = 0, j = 0;

        while (i < left.size() && j < right.size()) {
            if (left.get(i).getScore() >= right.get(j).getScore()) {
                result.add(left.get(i++));
            } else {
                result.add(right.get(j++));
            }
        }

        while (i < left.size()) result.add(left.get(i++));
        while (j < right.size()) result.add(right.get(j++));

        return result;
    }
}
