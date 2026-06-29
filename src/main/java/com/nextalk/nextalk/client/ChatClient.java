package com.nextalk.nextalk.client;

import java.io.*;
import java.net.*;
import java.util.Arrays;

public class ChatClient {

    private static final String HOST = "localhost";
    private static final int PORT = 5000;

    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;
    private String username;
    private MessageListener listener;

    public interface MessageListener {
        void onMessageReceived(String sender, String message);
        void onUserListUpdated(java.util.List<String> users);
    }

    public ChatClient(String username, MessageListener listener) {
        this.username = username;
        this.listener = listener;
    }

    public void connect() {

        new Thread(() -> {

            try {

                socket = new Socket(HOST, PORT);

                in = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));

                out = new PrintWriter(socket.getOutputStream(), true);

                // Send username first
                out.println(username);

                String message;

                while ((message = in.readLine()) != null) {

                    if (message.startsWith("SERVER:")) {

                        listener.onMessageReceived(
                                "🔔 Server",
                                message.substring(7));

                    }
                    else if (message.startsWith("USERS:")) {

                        String users = message.substring(6);

                        listener.onUserListUpdated(
                                Arrays.asList(users.split(",")));

                    }
                    else {

                        int idx = message.indexOf(":");

                        if (idx != -1) {

                            String sender = message.substring(0, idx);
                            String text = message.substring(idx + 1);

                            listener.onMessageReceived(sender, text);
                        }
                    }
                }

            } catch (Exception e) {

                System.out.println("Connection error: " + e.getMessage());

            }

        }).start();
    }

    public void sendMessage(String message) {

        if (out != null)
            out.println(message);

    }

    public void disconnect() {

        try {

            if (socket != null)
                socket.close();

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }
    }
}