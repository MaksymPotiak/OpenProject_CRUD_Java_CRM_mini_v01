package com.example.creactjavafx;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class WindowChangeExample extends Application {

    private Stage primaryStage;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;
        primaryStage.setTitle("Приклад заміни вікна");

        // Створюємо мітку та кнопку для першої сцени
        Label label1 = new Label("Це перша сцена");
        Button button1 = new Button("Перейти на другу сцену");
        button1.setOnAction(event -> showSecondScene());

        // Розміщуємо елементи у вертикальному контейнері для першої сцени
        VBox root1 = new VBox(20);
        root1.getChildren().addAll(label1, button1);
        Scene scene1 = new Scene(root1, 300, 200);

        primaryStage.setScene(scene1);
        primaryStage.show();
    }

    private void showSecondScene() {
        // Створюємо мітку та кнопку для другої сцени
        Label label2 = new Label("Це друга сцена");
        Button button2 = new Button("Повернутися до першої сцени");
        button2.setOnAction(event -> showFirstScene());

        // Розміщуємо елементи у вертикальному контейнері для другої сцени
        VBox root2 = new VBox(20);
        root2.getChildren().addAll(label2, button2);
        Scene scene2 = new Scene(root2, 300, 200);

        primaryStage.setScene(scene2);
    }

    private void showFirstScene() {
        // Повертаємося до першої сцени
        primaryStage.setScene(primaryStage.getScene());
    }
}