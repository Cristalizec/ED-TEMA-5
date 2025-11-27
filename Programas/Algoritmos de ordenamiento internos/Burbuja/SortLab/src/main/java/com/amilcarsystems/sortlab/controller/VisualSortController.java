package com.amilcarsystems.sortlab.controller;


import com.amilcarsystems.sortlab.entity.VisualSortModel;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class VisualSortController {

    @FXML
    private Pane pane;

    @FXML
    private Button btnNext;

    private VisualSortModel model;

    private Rectangle[] bars;

    private final int[] values = {60, 20, 90, 40, 10, 70, 50};

    @FXML
    public void initialize() {
        model = new VisualSortModel(values);
        drawBars();
    }

    private void drawBars() {

        pane.getChildren().clear();

        int[] array = model.getArray();
        bars = new Rectangle[array.length];

        double x = 20;
        double width = 40;

        for (int i = 0; i < array.length; i++) {
            Rectangle rect = new Rectangle(x, 200 - array[i], width, array[i]);

            rect.setFill(Color.DODGERBLUE);

            bars[i] = rect;
            pane.getChildren().add(rect);

            x += 50;
        }
    }

    @FXML
    private void handleNextStep() {

        boolean stillSorting = model.nextStep();

        drawBars();

        if (!stillSorting) {
            btnNext.setText("DONE ✅");
            btnNext.setDisable(true);
        }
    }
}