package com.amilcarsystems.galaxysortfx.controller;

import com.amilcarsystems.galaxysortfx.entity.Planet;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.text.Text;

import java.util.Comparator;
import java.util.Random;

public class GalaxyController {

    @FXML private ListView<Planet> listView;
    @FXML private Text statusText;

    private final ObservableList<Planet> planets = FXCollections.observableArrayList();

    private final String[] names = {
            "Mercury", "Venus", "Earth", "Mars",
            "Jupiter", "Saturn", "Uranus", "Neptune",
            "Krypton", "Zenith", "Nova", "Xandar"
    };

    private final String[] types = {
            "Rocky", "Gas Giant", "Ice", "Exoplanet", "Mythic"
    };

    // 🌌 GENERA PLANETAS RANDOM
    @FXML
    public void generatePlanets() {
        planets.clear();
        Random random = new Random();

        for (int i = 0; i < 8; i++) {
            String name = names[random.nextInt(names.length)];
            String type = types[random.nextInt(types.length)];
            double mass = 1 + (50 * random.nextDouble());      // 1 – 50
            double distance = 10 + (500 * random.nextDouble()); // 10 – 500

            planets.add(new Planet(name, round(mass), round(distance), type));
        }

        listView.setItems(planets);
        statusText.setText("🌟 New galaxy system generated...");
    }

    // 🚀 SELECTION SORT POR MASA
    @FXML
    public void sortByMass() {

        for (int i = 0; i < planets.size() - 1; i++) {
            int minIndex = i;

            for (int j = i + 1; j < planets.size(); j++) {
                if (planets.get(j).getMass() < planets.get(minIndex).getMass()) {
                    minIndex = j;
                }
            }

            Planet temp = planets.get(minIndex);
            planets.set(minIndex, planets.get(i));
            planets.set(i, temp);
        }

        listView.refresh();
        statusText.setText("✅ Planets sorted by MASS using Selection Sort");
    }

    // 🌍 ORDENAR POR DISTANCIA (Java Comparator)
    @FXML
    public void sortByDistance() {
        FXCollections.sort(planets, Comparator.comparingDouble(Planet::getDistanceFromSun));
        listView.refresh();
        statusText.setText("✅ Planets sorted by DISTANCE from sun");
    }

    // 🔄 INVERTIR UNIVERSO
    @FXML
    public void invertUniverse() {
        FXCollections.reverse(planets);
        listView.refresh();
        statusText.setText("🔁 Universe order inverted");
    }

    // 🧹 LIMPIAR
    @FXML
    public void clearGalaxy() {
        planets.clear();
        statusText.setText("💀 Galaxy destroyed...");
    }

    private double round(double value){
        return Math.round(value * 100.0) / 100.0;
    }

}
