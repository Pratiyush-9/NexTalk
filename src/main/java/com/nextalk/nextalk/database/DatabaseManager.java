package com.nextalk.nextalk.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DatabaseManager {

    private static final String DB_URL = "jdbc:sqlite:nextalk.db";
    private static Connection connection;

    // Singleton connection
    public static synchronized Connection getConnection() throws Exception {

        if (connection == null || connection.isClosed()) {

            connection = DriverManager.getConnection(DB_URL);

            try (Statement stmt = connection.createStatement()) {

                stmt.execute("PRAGMA journal_mode=WAL");
                stmt.execute("PRAGMA busy_timeout=10000");
                stmt.execute("PRAGMA foreign_keys=ON");

            }
        }

        return connection;
    }

    // Create tables
    public static void initialize() {

        try {

            Connection conn = getConnection();

            try (Statement stmt = conn.createStatement()) {

                stmt.execute("""
                    CREATE TABLE IF NOT EXISTS users (
                        id INTEGER PRIMARY KEY AUTOINCREMENT,
                        username TEXT UNIQUE NOT NULL,
                        password TEXT NOT NULL,
                        created_at DATETIME DEFAULT CURRENT_TIMESTAMP
                    )
                """);

                stmt.execute("""
                    CREATE TABLE IF NOT EXISTS messages (
                        id INTEGER PRIMARY KEY AUTOINCREMENT,
                        sender TEXT NOT NULL,
                        room TEXT NOT NULL,
                        content TEXT NOT NULL,
                        sent_at DATETIME DEFAULT CURRENT_TIMESTAMP
                    )
                """);
            }

            System.out.println("Database initialized successfully!");

        } catch (Exception e) {

            System.out.println("Database error: " + e.getMessage());
            e.printStackTrace();

        }
    }

    // Close connection when application exits
    public static void closeConnection() {

        try {

            if (connection != null && !connection.isClosed()) {
                connection.close();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}