package com.amilcarsystems.digitexplorer.controller;

import com.amilcarsystems.digitexplorer.entity.DigitExplorer;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.FlowPane;

import java.util.List;
import java.util.Random;

public class DigitExplorerController {

    @FXML private TextField inputField;
    @FXML private Label phaseLabel;
    @FXML private FlowPane bucketPane;

    private int[] numbers;
    private int exp = 1;

    DigitExplorer explorer = new DigitExplorer();

    @FXML
    public void onGenerate(ActionEvent e) {

        Random rand = new Random();
        numbers = new int[10];

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = rand.nextInt(900) + 100;
        }

        mostrarArreglo();
    }

    @FXML
    public void onNextPhase(ActionEvent e) {

        int max = explorer.getMax(numbers);

        if (exp > max) {
            phaseLabel.setText("✅ Misión completada");
            return;
        }

        phaseLabel.setText("Current Mission: Digit " + exp);

        var buckets = explorer.getBuckets(numbers, exp);
        mostrarBuckets(buckets);

        numbers = explorer.collectFromBuckets(buckets);
        exp *= 10;
    }

    @FXML
    public void onReset(ActionEvent e) {
        exp = 1;
        bucketPane.getChildren().clear();
        phaseLabel.setText("Waiting...");
    }

    private void mostrarBuckets(List<List<Integer>> buckets) {

        bucketPane.getChildren().clear();

        for (int i = 0; i < buckets.size(); i++) {
            FlowPane box = new FlowPane();
            box.setVgap(6);
            box.setHgap(6);
            box.setPrefWidth(110);
            box.setStyle("-fx-border-color: black; -fx-border-width: 1");

            Label title = new Label("Bucket " + i);
            title.setStyle("-fx-font-weight: bold;");
            box.getChildren().add(title);

            for (int num : buckets.get(i)) {
                Label card = new Label(String.valueOf(num));
                card.setStyle(
                        "-fx-background-color: lightblue;" +
                                "-fx-border-color: black;" +
                                "-fx-border-radius: 4;" +
                                "-fx-padding: 4 8 4 8;"
                );
                box.getChildren().add(card);
            }

            bucketPane.getChildren().add(box);
        }
    }

    private void mostrarArreglo() {
        phaseLabel.setText("Numbers generated: Ready");
    }
}
