package com.example.creactjavafx;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainEntrance extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("operationClients.fxml"));
        Parent root = loader.load();

        // Отримуємо контролер для доступу до кнопок
        OperationController controller = loader.getController();
        controller.setDatabaseOperations(new DatabaseOperations());

        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.setTitle("Hospital");
        stage.show();
    }
}
