package com.enigmacamp.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnector {
    public static Connection getConnection() {
        try {
            String dbHost = System.getenv("DB_HOST");
            String dbPort = System.getenv("DB_PORT");
            String dbName = System.getenv("DB_NAME");
            String url = String.format("jdbc:postgresql://%s:%s/%s", dbHost, dbPort, dbName);
            String dbUsername = System.getenv("DB_USERNAME");
            String dbPassword = System.getenv("DB_PASSWORD");
            return DriverManager.getConnection(url, dbUsername, dbPassword);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}
