package com.amilcarsystems.directmergesimulator.controller;

import com.amilcarsystems.directmergesimulator.entity.FileStream;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.Button;

import java.util.ArrayList;
import java.util.List;

public class MergeFlowController {

    @FXML
    private TextArea txtStreamA;

    @FXML
    private TextArea txtStreamB;

    @FXML
    private TextArea txtResult;

    @FXML
    private Label lblMessage;

    @FXML
    private Button btnStart;

    private FileStream streamA;
    private FileStream streamB;

    private List<Integer> result = new ArrayList<>();

    @FXML
    public void initialize() {
        int[] dataA = {10, 20, 40, 80};
        int[] dataB = {5, 15, 60, 90};

        streamA = new FileStream(dataA);
        streamB = new FileStream(dataB);

        txtStreamA.setText(streamA.getAllAsString());
        txtStreamB.setText(streamB.getAllAsString());

        lblMessage.setText("Sistema listo para iniciar la fusión...");
    }

    @FXML
    public void onStartMerge() {

        if (streamA.isEmpty() && streamB.isEmpty()) {
            lblMessage.setText("La fusión ya terminó.");
            return;
        }

        Integer a = streamA.peek();
        Integer b = streamB.peek();

        if (a != null && b != null) {

            if (a < b) {
                result.add(streamA.pop());
                lblMessage.setText(a + " (Río A) es menor que " + b + " → pasa al flujo final");
            } else {
                result.add(streamB.pop());
                lblMessage.setText(b + " (Río B) es menor o igual que " + a + " → pasa al flujo final");
            }

        } else if (a != null) {
            result.add(streamA.pop());
            lblMessage.setText(a + " fue el último en Río A → pasa al flujo final");
        } else if (b != null) {
            result.add(streamB.pop());
            lblMessage.setText(b + " fue el último en Río B → pasa al flujo final");
        }

        txtResult.setText(result.toString());
        txtStreamA.setText(streamA.getAllAsString());
        txtStreamB.setText(streamB.getAllAsString());
    }

}
