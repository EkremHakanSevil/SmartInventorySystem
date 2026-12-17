package com.inventory.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final String URL = env("DB_URL", "jdbc:postgresql://localhost:5432/inventory_db");
    private static final String USER = env("DB_USER", "postgres");
    private static final String PASSWORD = env("DB_PASSWORD", null);

    // Her çağrıldığında yeni ve açık bir bağlantı üretir
    public static Connection getConnection() throws SQLException {
        if (PASSWORD == null) {
            throw new SQLException("DB_PASSWORD ortam degiskeni tanimli degil.");
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    private static String env(String name, String defaultValue) {
        String value = System.getenv(name);
        return value == null || value.isEmpty() ? defaultValue : value;
    }
}
