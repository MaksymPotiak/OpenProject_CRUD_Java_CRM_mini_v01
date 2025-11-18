package com.example.creactjavafx;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class EntranceController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Button EnterButton;

    @FXML
    private TextField LoginForm;

    @FXML
    private AnchorPane SaydPane;

    @FXML
    private Label TitleName;

    @FXML
    private AnchorPane bottomPane;

    @FXML
    private PasswordField passwordForm;

    @FXML
    private Button registrationButton;

    @FXML
    private Label labelPass;

    private WorkersDataBase workersDataBase;

    public void setWorkersDataBase(WorkersDataBase workersDataBase) {
        this.workersDataBase = workersDataBase;
    }

    @FXML
    void LoginField(ActionEvent event) {

    }

    @FXML
    void OnEnterButton(ActionEvent event) {

        String login = LoginForm.getText();
        String password = passwordForm.getText();

        boolean userExists = workersDataBase.userExists(login, password);

        if (login.isEmpty() || password.isEmpty()) {
            System.out.println("Name and department fields cannot be empty");
            return;  // Перериваємо виконання методу, якщо поля порожні
        }


        if (userExists) {
            System.out.println("Користувача знайдено в базі даних.");
        } else {
            System.out.println("Користувача не знайдено в базі даних.");
            labelPass.setText("Login or Password is not correct...!");
            return;
        }


        try {
            // Завантажуємо FXML-файл operationClients.fxml
            FXMLLoader loader = new FXMLLoader(getClass().getResource("operationClients.fxml"));
            Parent root = loader.load();

            // Отримуємо контролер для доступу до кнопок
            OperationController controller = loader.getController();
            controller.setDatabaseOperations(new DatabaseOperations());

            // Створюємо нове вікно для operationClients.fxml
            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setTitle("Operation Clients");
            stage.show();

            // Закриваємо поточне вікно (ds.fxml)
            ((Node) (event.getSource())).getScene().getWindow().hide();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    @FXML
    void OnRegistrationButton(ActionEvent event) {

        try {
            // Завантажуємо FXML-файл operationClients.fxml
            FXMLLoader loader = new FXMLLoader(getClass().getResource("registr.fxml"));
            Parent root = loader.load();

            // Отримуємо контролер для доступу до кнопок
            // Створюємо нове вікно для operationClients.fxml
            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setTitle("");
            stage.show();

            // Закриваємо поточне вікно (ds.fxml)
            ((Node) (event.getSource())).getScene().getWindow().hide();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    @FXML
    void passwordField(ActionEvent event) {

    }
}
