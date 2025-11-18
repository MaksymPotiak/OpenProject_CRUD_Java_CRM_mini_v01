package com.example.creactjavafx;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.net.URISyntaxException;
import java.nio.file.Path;
import java.nio.file.Paths;

public class MainApp extends Application {

    public static void main(String[] args) throws URISyntaxException {
        Path path = Paths.get(MainApp.class.getProtectionDomain().getCodeSource().getLocation().toURI());
        System.out.println(path.getParent());
        System.out.println(path.getParent().getParent());

        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {

        // Завантажуємо FXML-файл
        FXMLLoader loader = new FXMLLoader(getClass().getResource("ds.fxml"));
        Parent root = loader.load();

        EntranceController controller = loader.getController();
        controller.setWorkersDataBase(new WorkersDataBase());

        // Створюємо сцену
        Scene scene = new Scene(root);

        // Встановлюємо сцену для підмостків
        stage.setScene(scene);
        stage.show();
    }
}