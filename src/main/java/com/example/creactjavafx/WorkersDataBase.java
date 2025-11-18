package com.example.creactjavafx;
import java.sql.*;

public class WorkersDataBase {

    private static final String dbDB_URL = "jdbc:postgresql://localhost:5432/Hospital_Database_workers";
    private static final String dbUSER = "postgres";
    private static final String dbPASSWORD = "admin";


    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(dbDB_URL, dbUSER, dbPASSWORD);
    }

//    public void addUser(String name, String password) {
//        try (Connection connection = getConnection()) {
//            String insertQuery = "INSERT INTO worker (name, password) VALUES (?, ?)";
//            try (PreparedStatement preparedStatement = connection.prepareStatement(insertQuery)) {
//                preparedStatement.setString(1, name);
//                preparedStatement.setString(2, password);
//                preparedStatement.executeUpdate();
//                System.out.println("Користувача додано до бази даних.");
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//            System.err.println("Помилка при додаванні користувача до бази даних.");
//        }
//    }

    public void UserAdd(String EnterDepartment, String EnterLogin, String EnterPassword, String RepeatPassword) {
        String insertQuery = "INSERT INTO worker (department, name, password) VALUES (?, ?, ?)";
        try (Connection connection = getConnection(); // Отримуємо підключення до бази даних
             PreparedStatement preparedStatement = connection.prepareStatement(insertQuery)) {
            preparedStatement.setString(1, EnterDepartment);
            preparedStatement.setString(2, EnterLogin);
            preparedStatement.setString(3, EnterPassword); // Змінено 3 замість 4
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


//    public void revision(String name, String password) {
//        try (Connection connection = WorkersDataBase.getConnection()) {
//            retrieveEmployees(connection);
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//    }

    public boolean userExists(String name, String password) {
        try (Connection connection = getConnection()) {
            String query = "SELECT id FROM worker WHERE name = ? AND password = ?";
            try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
                preparedStatement.setString(1, name);
                preparedStatement.setString(2, password);
                try (ResultSet resultSet = preparedStatement.executeQuery()) {
                    return resultSet.next(); // Якщо є результат, користувач існує
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            System.err.println("Помилка при перевірці користувача");
        }
        return false;
    }



//    public static void main(String[] args) {
//        WorkersDataBase workersDataBase = new WorkersDataBase();
//        workersDataBase.addUser("Johin", "password123");
//        boolean userExists = workersDataBase.userExists("John", "passwo");
//        if (userExists) {
//            System.out.println("Користувач існує в базі даних.");
//        } else {
//            System.out.println("Користувача не знайдено в базі даних.");
//        }
//    }
}



