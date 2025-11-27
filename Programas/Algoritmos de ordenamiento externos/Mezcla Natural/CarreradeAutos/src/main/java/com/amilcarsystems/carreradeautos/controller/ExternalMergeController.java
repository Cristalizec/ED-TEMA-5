package com.amilcarsystems.carreradeautos.controller;


import com.amilcarsystems.carreradeautos.entity.Car;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ExternalMergeController {

    @FXML
    private TextField txtAmount;

    @FXML
    private ListView<String> listBefore;

    @FXML
    private ListView<String> listAfter;

    private List<Car> cars = new ArrayList<>();

    private final String[] carNames = {"Bolt", "Flash", "RacerX", "Thunder", "Speedster",
            "Zoom", "Vortex", "Blaze", "Nitro", "Phantom"};

    @FXML
    private void generateCars() {
        listBefore.getItems().clear();
        listAfter.getItems().clear();
        cars.clear();

        int amount = Integer.parseInt(txtAmount.getText());
        Random random = new Random();

        for (int i = 0; i < amount; i++) {
            String name = carNames[random.nextInt(carNames.length)];
            double time = 50 + (200 - 50) * random.nextDouble(); // entre 50s y 200s
            Car car = new Car(name, time);
            cars.add(car);
            listBefore.getItems().add(car.toString());
        }
    }

    @FXML
    private void sortExternalMerge() {
        List<Car> sorted = externalMergeSort(cars);
        listAfter.getItems().clear();
        for (Car car : sorted) {
            listAfter.getItems().add(car.toString());
        }
    }

    // ===================== EXTERNAL MERGE SIMULATION =====================
    private List<Car> externalMergeSort(List<Car> list) {
        // Simulamos mezcla externa dividiendo en "bloques"
        if (list.size() <= 1) return list;

        int mid = list.size() / 2;
        List<Car> left = externalMergeSort(new ArrayList<>(list.subList(0, mid)));
        List<Car> right = externalMergeSort(new ArrayList<>(list.subList(mid, list.size())));

        return merge(left, right);
    }

    private List<Car> merge(List<Car> left, List<Car> right) {
        List<Car> result = new ArrayList<>();
        int i = 0, j = 0;

        while (i < left.size() && j < right.size()) {
            if (left.get(i).getTime() <= right.get(j).getTime()) {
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
