package com.amilcarsystems.naturalmergesort.controller;

import com.amilcarsystems.naturalmergesort.entity.City;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class NaturalMergeController {

    @FXML
    private TextField txtAmount;

    @FXML
    private ListView<String> listBefore;

    @FXML
    private ListView<String> listAfter;

    private List<City> cities = new ArrayList<>();

    private final String[] cityNames = {
            "Orion", "Neo Tokyo", "Aldebaran", "Nova Prime",
            "Zion", "Atlantis", "Helios", "Cyberia", "Kripton", "Olympus"
    };

    @FXML
    private void generateCities() {
        listBefore.getItems().clear();
        listAfter.getItems().clear();
        cities.clear();

        int amount = Integer.parseInt(txtAmount.getText());
        Random random = new Random();

        for (int i = 0; i < amount; i++) {
            String name = cityNames[random.nextInt(cityNames.length)];
            int population = random.nextInt(900000) + 100000; // 100k - 1M
            City city = new City(name, population);
            cities.add(city);
            listBefore.getItems().add(city.toString());
        }
    }

    @FXML
    private void sortNaturalMerge() {
        List<City> sorted = naturalMergeSort(cities);

        listAfter.getItems().clear();
        for (City city : sorted) {
            listAfter.getItems().add(city.toString());
        }
    }

    // ====================== NATURAL MERGE SORT =========================

    private List<City> naturalMergeSort(List<City> list) {
        if (list.size() <= 1) return list;

        List<List<City>> runs = new ArrayList<>();

        List<City> run = new ArrayList<>();
        run.add(list.get(0));

        for (int i = 1; i < list.size(); i++) {
            if (list.get(i).getPopulation() >= list.get(i - 1).getPopulation()) {
                run.add(list.get(i));
            } else {
                runs.add(run);
                run = new ArrayList<>();
                run.add(list.get(i));
            }
        }
        runs.add(run);

        while (runs.size() > 1) {
            List<List<City>> newRuns = new ArrayList<>();

            for (int i = 0; i < runs.size(); i += 2) {
                if (i + 1 < runs.size()) {
                    newRuns.add(merge(runs.get(i), runs.get(i + 1)));
                } else {
                    newRuns.add(runs.get(i));
                }
            }
            runs = newRuns;
        }

        return runs.get(0);
    }

    private List<City> merge(List<City> left, List<City> right) {
        List<City> result = new ArrayList<>();
        int i = 0, j = 0;

        while (i < left.size() && j < right.size()) {
            if (left.get(i).getPopulation() <= right.get(j).getPopulation()) {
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
