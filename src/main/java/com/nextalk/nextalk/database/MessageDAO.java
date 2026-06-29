package com.nextalk.nextalk.database;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MessageDAO {

    public static class ChatMessage {
        private final String sender;
        private final String room;
        private final String content;
        private final String time;

        public ChatMessage(String sender, String room, String content, String time) {
            this.sender = sender;
            this.room = room;
            this.content = content;
            this.time = time;
        }

        public String getSender() {
            return sender;
        }

        public String getRoom() {
            return room;
        }

        public String getContent() {
            return content;
        }

        public String getTime() {
            return time;
        }
    }

    // Save message
    public static void saveMessage(String sender, String room, String content) {

        try {
            Connection conn = DatabaseManager.getConnection();

            try (PreparedStatement stmt = conn.prepareStatement(
                    "INSERT INTO messages(sender, room, content) VALUES(?,?,?)")) {

                stmt.setString(1, sender);
                stmt.setString(2, room);
                stmt.setString(3, content);

                stmt.executeUpdate();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Load all messages of one room
    public static List<ChatMessage> loadMessages(String room) {

        List<ChatMessage> list = new ArrayList<>();

        try {

            Connection conn = DatabaseManager.getConnection();

            try (PreparedStatement stmt = conn.prepareStatement(
                    "SELECT sender, room, content, sent_at FROM messages WHERE room=? ORDER BY id")) {

                stmt.setString(1, room);

                try (ResultSet rs = stmt.executeQuery()) {

                    while (rs.next()) {

                        list.add(new ChatMessage(
                                rs.getString("sender"),
                                rs.getString("room"),
                                rs.getString("content"),
                                rs.getString("sent_at")
                        ));

                    }

                }

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return list;
    }
}