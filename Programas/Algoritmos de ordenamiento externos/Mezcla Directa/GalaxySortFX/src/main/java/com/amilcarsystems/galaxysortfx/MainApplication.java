package com.amilcarsystems.galaxysortfx;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MainApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("galaxy-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 650, 520);
        stage.setTitle("\uD83C\uDF0C Galaxy Sort FX - Amilcar Systems!");
        stage.setScene(scene);
        stage.show();
    }
}
