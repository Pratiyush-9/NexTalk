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
            PreparedStatement check = conn.prepareStatement(
                    "SELECT id FROM users WHERE username = ?"
            );
            check.setString(1, username);
            ResultSet rs = check.executeQuery();
            if (rs.next()) {
                return false; // Username already taken
            }

            // Hash password before saving
            String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());

            // Insert new user
            PreparedStatement stmt = conn.prepareStatement(
                    "INSERT INTO users (username, password) VALUES (?, ?)"
            );
            stmt.setString(1, username);
            stmt.setString(2, hashedPassword);
            stmt.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Register error: " + e.getMessage());
            return false;
        }
    }

    // Login - check username and password
    public static User loginUser(String username, String password) {
        try {
            Connection conn = DatabaseManager.getConnection();
            PreparedStatement stmt = conn.prepareStatement(
                    "SELECT * FROM users WHERE username = ?"
            );
            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String hashedPassword = rs.getString("password");
                // Verify password with BCrypt
                if (BCrypt.checkpw(password, hashedPassword)) {
                    return new User(
                            rs.getInt("id"),
                            rs.getString("username"),
                            hashedPassword
                    );
                }
            }
        } catch (Exception e) {
            System.out.println("Login error: " + e.getMessage());
        }
        return null; // Login failed
    }
}