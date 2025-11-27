package com.amilcarsystems.radixsortvisualsimulator.controller;

import com.amilcarsystems.radixsortvisualsimulator.entity.RadixSortModel;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.util.Duration;

import java.util.List;
import java.util.Random;

public class RadixSortController {

    @FXML private HBox barsBox;
    @FXML private Text statusText;

    private int[] numbers = new int[15];
    private final RadixSortModel model = new RadixSortModel();

    @FXML
    public void initialize() {
        generateRandom();
        drawBars();
    }

    @FXML
    public void shuffle() {
        generateRandom();
        drawBars();
        statusText.setText("Shuffled!");
    }

    @FXML
    public void start() {
        List<int[]> steps = model.getSteps(numbers.clone());

        Timeline timeline = new Timeline();
        int delay = 0;

        for (int[] step : steps) {
            timeline.getKeyFrames().add(
                    new KeyFrame(Duration.seconds(delay++), e -> drawStep(step))
            );
        }

        timeline.play();
        statusText.setText("Sorting...");
    }

    private void generateRandom() {
        Random random = new Random();
        for (int i = 0; i < numbers.length; i++)
            numbers[i] = random.nextInt(300) + 10;
    }

    private void drawBars() {
        barsBox.getChildren().clear();
        for (int num : numbers) {
            Rectangle bar = new Rectangle(25, num);
            bar.setFill(Color.CORNFLOWERBLUE);
            barsBox.getChildren().add(bar);
        }
    }

    private void drawStep(int[] step) {
        barsBox.getChildren().clear();
        for (int num : step) {
            Rectangle bar = new Rectangle(25, num);
            bar.setFill(Color.LIMEGREEN);
            barsBox.getChildren().add(bar);
        }
    }
}

