package com.amilcarsystems.externalnaturalmergesort;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MainApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("Natural-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 520, 420);
        stage.setTitle("External Natural Merge Sort!");
        stage.setScene(scene);
        stage.show();
    }
}
