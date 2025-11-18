package com.example.creactjavafx;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class RegistrationController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Button BackButton;

    @FXML
    private TextField EnterDepartment;

    @FXML
    private TextField EnterLogin;

    @FXML
    private PasswordField EnterPassword;

    @FXML
    private Button NextButton;

    @FXML
    private PasswordField RepeatPassword;

    @FXML
    private RadioButton radioLedi;

    @FXML
    private RadioButton radioMan;

    @FXML
    private Label labelExp;

    @FXML
    private ToggleGroup genderToggleGroup;


    @FXML
    void OnBackButton(ActionEvent event) {

        try {
            // Завантажуємо FXML-файл operationClients.fxml
            FXMLLoader loader = new FXMLLoader(getClass().getResource("ds.fxml"));
            Parent root = loader.load();

            // Отримуємо контролер для доступу до кнопок
            EntranceController controller = loader.getController();
            controller.setWorkersDataBase(new WorkersDataBase());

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
    void OnEnterDepartment(ActionEvent event) {

    }

    @FXML
    void OnEnterLogin(ActionEvent event) {

    }

    @FXML
    void OnEnterPassword(ActionEvent event) {

    }


    @FXML
    void OnNextButton(ActionEvent event) {

        String enterDepartment = EnterDepartment.getText();
        String enterLogin = EnterLogin.getText();
        String enterPassword = EnterPassword.getText();
        String repeatPassword = RepeatPassword.getText();

        if (enterDepartment.isEmpty() || enterLogin.isEmpty() || enterPassword.isEmpty() || repeatPassword.isEmpty()) {
            System.out.println("Fields cannot be empty");
            labelExp.setText("All fields must be filled...!");
            return;  // Перериваємо виконання методу, якщо поля порожні
        }

        if (!enterPassword.equals(repeatPassword)) {
            System.out.println("Passwords do not match");
            labelExp.setText("Passwords do not match...!");
            return;
        }

        // Тут додаємо користувача до бази даних
        WorkersDataBase workersDataBase = new WorkersDataBase();
        String gender = radioLedi.isSelected() ? "Female" : "Male";
        workersDataBase.UserAdd(enterDepartment, enterLogin, enterPassword, repeatPassword);

        // Тут додайте код для додавання користувача до бази даних
//        private void addUser(enterDepartment, enterLogin, enterPassword, repeatPassword);

        // Завантажуємо FXML-файл operationClients.fxml
        FXMLLoader loader = new FXMLLoader(getClass().getResource("operationClients.fxml"));
        try {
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
    void OnRadioLedi(ActionEvent event) {
        radioMan.setSelected(false);
    }

    @FXML
    void OnRadioMan(ActionEvent event) {
        radioLedi.setSelected(false);
    }

    @FXML
    void OnRepeatPassword(ActionEvent event) {

    }

    @FXML
    void initialize() {

    }

}