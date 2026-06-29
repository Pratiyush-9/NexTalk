package com.nextalk.nextalk.database;

import com.nextalk.nextalk.model.User;
import org.mindrot.jbcrypt.BCrypt;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {

    // Register a new user
    public static boolean registerUser(String username, String password) {

        try {
            Connection conn = DatabaseManager.getConnection();

            // Check if username already exists
            try (PreparedStatement check = conn.prepareStatement(
                    "SELECT id FROM users WHERE username = ?")) {

                check.setString(1, username);

                try (ResultSet rs = check.executeQuery()) {

                    if (rs.next()) {
                        return false; // Username already exists
                    }
                }
            }

            // Hash password
            String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());

            // Insert new user
            try (PreparedStatement stmt = conn.prepareStatement(
                    "INSERT INTO users (username, password) VALUES (?, ?)")) {

                stmt.setString(1, username);
                stmt.setString(2, hashedPassword);

                stmt.executeUpdate();
            }

            return true;

        } catch (Exception e) {
            System.out.println("Register error: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Login user
    public static User loginUser(String username, String password) {

        try {
            Connection conn = DatabaseManager.getConnection();

            try (PreparedStatement stmt = conn.prepareStatement(
                    "SELECT * FROM users WHERE username = ?")) {

                stmt.setString(1, username);

                try (ResultSet rs = stmt.executeQuery()) {

                    if (rs.next()) {

                        String hashedPassword = rs.getString("password");

                        if (BCrypt.checkpw(password, hashedPassword)) {

                            return new User(
                                    rs.getInt("id"),
                                    rs.getString("username"),
                                    hashedPassword
                            );
                        }
                    }
                }
            }

        } catch (Exception e) {
            System.out.println("Login error: " + e.getMessage());
            e.printStackTrace();
        }

        return null;
    }
}