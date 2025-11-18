package com.example.creactjavafx;
import javafx.scene.control.Alert.AlertType;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class OperationController {
    @FXML
    private TextField idField;
    @FXML
    private TextField succ;
    @FXML
    private TextField nameField;
    @FXML
    private  TextField departmentField;
    @FXML
    private Button OnAddButton;

    @FXML
    private TextArea tostr;

    @FXML
    private AnchorPane SaydPane;

    @FXML
    private AnchorPane bottomPane;

    @FXML
    private Button fifeButton;

    @FXML
    private Button forButton;

    @FXML
    private Button oneButton;

    @FXML
    private Button threButton;

    @FXML
    private Button twoButton;

    private DatabaseOperations databaseOperations;

    public void setDatabaseOperations(DatabaseOperations databaseOperations) {
        this.databaseOperations = databaseOperations;
    }

    @FXML
    void OnFifeButton(ActionEvent event) {

    }

    @FXML
    void OnForButton(ActionEvent event) {
        String idText = idField.getText();

        if (idText.isEmpty()) {
            showAlert("ID field cannot be empty", AlertType.WARNING);
            return;
        }

        try {
            int id = Integer.parseInt(idText);
            Connection connection = databaseOperations.getConnection();
            deleteEmployee(connection, id);
            connection.close();
            showAlert("Client deleted successfully", AlertType.INFORMATION);
        } catch (NumberFormatException e) {
            showAlert("Invalid ID format", AlertType.ERROR);
        } catch (SQLException e) {
            e.printStackTrace();
            showAlert("An error occurred while deleting client", AlertType.ERROR);
        }
    }

    private void deleteEmployee(Connection connection, int id) throws SQLException {
        String deleteQuery = "DELETE FROM clients WHERE id = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(deleteQuery)) {
            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
        }
    }

    private void showAlert(String message, AlertType alertType) {
        Alert alert = new Alert(alertType);
        alert.setTitle("Information");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    


    @FXML
    void OnThreButton(ActionEvent event) {
        String idText = idField.getText();
        String name = nameField.getText();
        String department = departmentField.getText();

        if (idText.isEmpty() || name.isEmpty() || department.isEmpty()) {
            EditShowAlert("All fields must be filled", AlertType.WARNING);
            return;
        }

        try {
            int id = Integer.parseInt(idText);
            Connection connection = databaseOperations.getConnection();
            editEmployee(connection, id, name, department);
            connection.close();
            EditShowAlert("Client updated successfully", AlertType.INFORMATION);
        } catch (NumberFormatException e) {
            EditShowAlert("Invalid ID format", AlertType.ERROR);
        } catch (SQLException e) {
            e.printStackTrace();
            EditShowAlert("An error occurred while updating client", AlertType.ERROR);
        }
    }

    private void editEmployee(Connection connection, int id, String name, String department) throws SQLException {
        String updateQuery = "UPDATE clients SET name = ?, department = ? WHERE id = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(updateQuery)) {
            preparedStatement.setString(1, name);
            preparedStatement.setString(2, department);
            preparedStatement.setInt(3, id);
            preparedStatement.executeUpdate();
        }
    }

    private void EditShowAlert(String message, AlertType alertType) {
        Alert EditAlert = new Alert(alertType);
        EditAlert.setTitle("Information");
        EditAlert.setHeaderText(null);
        EditAlert.setContentText(message);
        EditAlert.showAndWait();
}


    @FXML
    void onOneButton(ActionEvent event) {
        String name = nameField.getText();
        String department = departmentField.getText();

        if (name.isEmpty() || department.isEmpty()) {
            System.out.println("Name and department fields cannot be empty");
            Platform.runLater(() -> { succ.clear();
            succ.appendText("Name and department fields cannot be empty");
            });
            return;  // Перериваємо виконання методу, якщо поля порожні
        }

        try {
            Connection connection = databaseOperations.getConnection();

            // Перевірка, чи існує клієнт з таким ім'ям в базі даних
            if (clientExists(connection, name)) {
                System.err.println("Error: This Client already exists in the database");
                Platform.runLater(() -> { succ.clear();
                succ.appendText("Error: This Client already exists in the database");
                });
                connection.close();
                return;
            }

            insertEmployee(connection, name, department);
            connection.close();
            System.out.println("Client inserted successfully");
            Platform.runLater(() -> { succ.clear();
            succ.appendText("Client inserted successfully");
            });
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private boolean ClientExists(Connection connection, String name) throws SQLException {
        String query = "SELECT COUNT(*) FROM clients WHERE name = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setString(1, name);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    int count = resultSet.getInt(1);
                    return count > 0;
                }
            }
        }
        return false;
    }



    @FXML
    void onTwoButton(ActionEvent event) {
        try (Connection connection = databaseOperations.getConnection()) {
            retrieveEmployees(connection);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void initialize() {
        fifeButton.setOnAction(event -> {
            fifeButton.getScene().getWindow().hide();

            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(getClass().getResource("test.fxml"));

            try {
                loader.load();
            } catch (IOException e) {
                e.printStackTrace();
            }
            Parent root = loader.getRoot();
            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.show();
        });
    }   //  The code responsible for updating the window after clicking on the button

    private void insertEmployee(Connection connection, String name, String department) throws SQLException {
        String insertQuery = "INSERT INTO clients (name, department) VALUES (?, ?)";
        try (PreparedStatement preparedStatement = connection.prepareStatement(insertQuery)) {
            preparedStatement.setString(1, name);
            preparedStatement.setString(2, department);
            preparedStatement.executeUpdate();
        }
    }

    private void retrieveEmployees(Connection connection) throws SQLException {
        String selectQuery = "SELECT id, name, department FROM clients";
        StringBuilder clientsData = new StringBuilder();
        try (PreparedStatement preparedStatement = connection.prepareStatement(selectQuery);
             ResultSet resultSet = preparedStatement.executeQuery()) {

            clientsData.append("Clients:\n");
            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                String department = resultSet.getString("department");
                clientsData.append("ID: ").append(id).append(", Name: ").append(name).append(", Department: ").append(department).append("\n");
            }
        }
        // Оновлення TextArea у потоці JavaFX
        Platform.runLater(() -> tostr.appendText(clientsData.toString()));
    }

    public void OnAddButton(ActionEvent event) {
        String name = nameField.getText();
        String department = departmentField.getText();

        if (name.isEmpty() || department.isEmpty()) {
            System.out.println("Name and department fields cannot be empty");
            Platform.runLater(() -> { succ.clear();
            succ.appendText("Name and department fields cannot be empty");
            });
            return;  // Перериваємо виконання методу, якщо поля порожні
        }

        try {
            Connection connection = databaseOperations.getConnection();

            // Перевірка, чи існує клієнт з таким ім'ям в базі даних
            if (clientExists(connection, name)) {
                System.err.println("Error: This Client already exists in the database");
                Platform.runLater(() -> { succ.clear();
                succ.appendText("Error: This Client already exists in the database");
                });
                connection.close();
                return;
            }

            insertEmployee(connection, name, department);
            connection.close();
            System.out.println("Client inserted successfully");
            Platform.runLater(() -> { succ.clear();
            succ.appendText("Client inserted successfully");
            });
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private boolean clientExists(Connection connection, String name) throws SQLException {
        String query = "SELECT COUNT(*) FROM clients WHERE name = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setString(1, name);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    int count = resultSet.getInt(1);
                    return count > 0;
                }
            }
        }
        return false;
    }

    public void OnDepartmentField(ActionEvent event) {
    }

    public void OnNameField(ActionEvent event) {
    }
}
