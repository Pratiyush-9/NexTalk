package com.nextalk.nextalk.server;

import java.io.*;
import java.net.*;
import com.nextalk.nextalk.database.MessageDAO;

public class ClientHandler implements Runnable {

    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;
    private String username;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try {
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream(), true);

            // First message from client is always the username
            username = in.readLine();
            Server.broadcastUserList();
            System.out.println(username + " joined the chat!");

            // Notify everyone someone joined
            Server.broadcast("SERVER:" + username + " joined the chat!", this);

            // Keep listening for messages
            String message;
            while ((message = in.readLine()) != null) {

                System.out.println(username + ": " + message);

                MessageDAO.saveMessage(username, "general", message);

                Server.broadcast(username + ":" + message, this);
            }

        } catch (Exception e) {
            System.out.println("Client error: " + e.getMessage());
        } finally {
            Server.removeClient(this);
            Server.broadcastUserList();
            try { socket.close(); } catch (Exception e) { }
        }
    }

    public void sendMessage(String message) {
        out.println(message);
    }

    public String getUsername() {
        return username;
    }
}