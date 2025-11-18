package com.example.creactjavafx;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseOperations {
    private static final String DB_URL = "jdbc:postgresql://localhost:5432/Hospital_Clients";
    private static final String USER = "postgres";
    private static final String PASSWORD = "admin";

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, USER, PASSWORD);
    }
}
