package com.amilcarsystems.battleheapsortfx.controller;

import com.amilcarsystems.battleheapsortfx.entity.Warrior;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class BattleController {

    @FXML
    private TextField txtWarriors;

    @FXML
    private TextArea txtArena;

    @FXML
    private Button btnGenerate;

    @FXML
    private Button btnStartBattle;

    private List<Warrior> warriors = new ArrayList<>();

    // GENERAR GUERREROS
    @FXML
    public void generateWarriors() {
        txtArena.clear();
        warriors.clear();

        int n;

        try {
            n = Integer.parseInt(txtWarriors.getText());
        } catch (Exception e) {
            txtArena.setText("⚠️ Enter a valid number of warriors.");
            return;
        }

        Random random = new Random();

        for (int i = 1; i <= n; i++) {
            int power = random.nextInt(100) + 1;
            warriors.add(new Warrior("Warrior " + i, power));
        }

        txtArena.appendText("🏹 WARRIORS ENTERING THE ARENA:\n\n");
        for (Warrior w : warriors) {
            txtArena.appendText(w.toString() + "\n");
        }
    }

    // INICIAR BATALLA (HEAPSORT + FIGHT)
    @FXML
    public void startBattle() {
        if (warriors.isEmpty()) {
            txtArena.setText("⚠️ Generate warriors first.");
            return;
        }

        txtArena.appendText("\n⚔️ BATTLE BEGINS (HeapSort Arena)...\n\n");

        heapSortBattle(warriors);

        txtArena.appendText("\n🏆 FINAL RANKING (Sorted by Power):\n\n");
        for (int i = warriors.size() - 1; i >= 0; i--) {
            txtArena.appendText(warriors.get(i).toString() + "\n");
        }
    }

    // HEAPSORT CON BATALLAS
    private void heapSortBattle(List<Warrior> list) {
        int n = list.size();

        // Construir MAX HEAP
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(list, n, i);
        }

        // Extraer elementos uno por uno
        for (int i = n - 1; i > 0; i--) {

            // BATALLA
            Warrior king = list.get(0);
            Warrior challenger = list.get(i);

            txtArena.appendText("⚔️ " + king.getName() + " fights " + challenger.getName() + "\n");

            king.attack(challenger);
            challenger.attack(king);

            // Intercambiar
            Warrior temp = list.get(0);
            list.set(0, list.get(i));
            list.set(i, temp);

            // Nuevo heap
            heapify(list, i, 0);
        }
    }

    // HEAPIFY
    private void heapify(List<Warrior> list, int n, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n && list.get(left).getPower() > list.get(largest).getPower())
            largest = left;

        if (right < n && list.get(right).getPower() > list.get(largest).getPower())
            largest = right;

        if (largest != i) {
            Warrior swap = list.get(i);
            list.set(i, list.get(largest));
            list.set(largest, swap);

            heapify(list, n, largest);
        }
    }
}
