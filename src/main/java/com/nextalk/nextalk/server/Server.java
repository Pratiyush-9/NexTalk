package com.nextalk.nextalk.server;

import java.io.*;
import java.net.*;
import java.util.*;

public class Server {

    private static final int PORT = 5000;
    // List of all connected clients
    private static List<ClientHandler> clients = new ArrayList<>();

    public static void start() {
        new Thread(() -> {
            try {
                ServerSocket serverSocket = new ServerSocket(PORT);
                System.out.println("NexTalk Server started on port " + PORT);
                while (true) {
                    Socket clientSocket = serverSocket.accept();
                    System.out.println("New client connected: " + clientSocket.getInetAddress());
                    ClientHandler handler = new ClientHandler(clientSocket);
                    clients.add(handler);
                    new Thread(handler).start();
                }
            } catch (java.net.BindException e) {
                System.out.println("Server already running - connecting as client only");
            } catch (Exception e) {
                System.out.println("Server error: " + e.getMessage());
            }
        }).start();
    }

    // Send message to ALL connected clients
    public static void broadcast(String message, ClientHandler sender) {

        for (ClientHandler client : clients) {

            if (client != sender) {
                client.sendMessage(message);
            }

        }
    }

    public static void broadcastUserList() {

        StringBuilder sb = new StringBuilder("USERS:");

        for (int i = 0; i < clients.size(); i++) {

            ClientHandler c = clients.get(i);

            if (c.getUsername() != null) {

                sb.append(c.getUsername());

                if (i != clients.size() - 1)
                    sb.append(",");
            }
        }

        String users = sb.toString();

        for (ClientHandler client : clients) {

            client.sendMessage(users);

        }
    }

    // Remove client when they disconnect
    public static void removeClient(ClientHandler client) {
        clients.remove(client);
        System.out.println("Client disconnected. Total: " + clients.size());

    }

    // Get list of online usernames
    public static List<String> getOnlineUsers() {
        List<String> users = new ArrayList<>();
        for (ClientHandler client : clients) {
            if (client.getUsername() != null) {
                users.add(client.getUsername());
            }
        }
        return users;
    }
}