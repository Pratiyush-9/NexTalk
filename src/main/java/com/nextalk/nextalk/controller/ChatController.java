package com.nextalk.nextalk.controller;

import com.nextalk.nextalk.client.ChatClient;
import com.nextalk.nextalk.database.MessageDAO;
import com.nextalk.nextalk.database.MessageDAO.ChatMessage;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;
import javafx.stage.Stage;

public class ChatController {

    @FXML private VBox messagesBox;
    @FXML private TextField messageInput;
    @FXML private ScrollPane scrollPane;
    @FXML private Label currentUserLabel;
    @FXML private Label roomTitleLabel;
    @FXML private Label roomDescLabel;
    @FXML private Label generalRoom;
    @FXML private Label techRoom;
    @FXML private Label randomRoom;
    @FXML private ListView<String> usersList;
    @FXML private Button logoutButton;

    private String currentUser = "User";
    private String currentRoom = "general";
    private ChatClient chatClient;

    @FXML
    public void initialize() {

        messagesBox.heightProperty().addListener((obs, oldVal, newVal) ->
                scrollPane.setVvalue(1.0));

        messageInput.setOnKeyPressed(e -> {
            if (e.getCode().toString().equals("ENTER"))
                handleSend();
        });

        generalRoom.setOnMouseClicked(e ->
                switchRoom("general", "General discussion for everyone"));

        techRoom.setOnMouseClicked(e ->
                switchRoom("tech-talk", "Tech discussions"));

        randomRoom.setOnMouseClicked(e ->
                switchRoom("random", "Random topics"));
    }

    public void setCurrentUser(String username) {

        currentUser = username;
        currentUserLabel.setText("👤 " + username);

        chatClient = new ChatClient(username, new ChatClient.MessageListener() {

            @Override
            public void onMessageReceived(String sender, String message) {

                Platform.runLater(() ->

                        addMessage(sender, message, sender.equals(currentUser))

                );
            }

            @Override
            public void onUserListUpdated(java.util.List<String> users) {

                Platform.runLater(() -> {

                    usersList.getItems().clear();

                    for (String user : users) {
                        usersList.getItems().add("🟢 " + user);
                    }
                });
            }
        });

        chatClient.connect();
        loadMessages();
    }

    @FXML
    public void handleSend() {

        String text = messageInput.getText().trim();

        if (text.isEmpty())
            return;

        addMessage(currentUser, text, true);

        if (chatClient != null)
            chatClient.sendMessage(text);

        messageInput.clear();
    }

    private void switchRoom(String room, String desc) {

        currentRoom = room;

        roomTitleLabel.setText("# " + room);
        roomDescLabel.setText(desc);

        String defaultStyle =
                "-fx-padding:7 10;-fx-text-fill:#6B7280;-fx-cursor:hand;";

        String activeStyle =
                "-fx-padding:7 10;" +
                        "-fx-background-color:#E0E7FF;" +
                        "-fx-background-radius:6;" +
                        "-fx-text-fill:#4F46E5;" +
                        "-fx-font-weight:bold;" +
                        "-fx-cursor:hand;";

        generalRoom.setStyle(defaultStyle);
        techRoom.setStyle(defaultStyle);
        randomRoom.setStyle(defaultStyle);

        switch (room) {

            case "general" -> generalRoom.setStyle(activeStyle);
            case "tech-talk" -> techRoom.setStyle(activeStyle);
            case "random" -> randomRoom.setStyle(activeStyle);
        }

        loadMessages();
    }

    public void addMessage(String sender,
                           String text,
                           boolean isMine) {

        HBox row = new HBox();
        row.setPadding(new Insets(2));

        VBox bubble = new VBox(3);

        Label name = new Label(sender);

        name.setStyle(
                "-fx-font-size:11px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-text-fill:" +
                        (isMine ? "#4F46E5;" : "#374151;")
        );

        Text msg = new Text(text);
        msg.setWrappingWidth(380);

        TextFlow flow = new TextFlow(msg);

        bubble.getChildren().addAll(name, flow);

        if (isMine) {

            bubble.setStyle(
                    "-fx-background-color:#EEF2FF;" +
                            "-fx-background-radius:10 0 10 10;" +
                            "-fx-padding:8 12;"
            );

            row.setAlignment(Pos.CENTER_RIGHT);

        } else {

            bubble.setStyle(
                    "-fx-background-color:#F3F4F6;" +
                            "-fx-background-radius:0 10 10 10;" +
                            "-fx-padding:8 12;"
            );

            row.setAlignment(Pos.CENTER_LEFT);
        }

        row.getChildren().add(bubble);
        messagesBox.getChildren().add(row);
    }

    private void loadMessages() {

        messagesBox.getChildren().clear();

        for (ChatMessage msg : MessageDAO.loadMessages(currentRoom)) {

            boolean mine =
                    msg.getSender().equals(currentUser);

            addMessage(
                    msg.getSender(),
                    msg.getContent(),
                    mine
            );
        }
    }

    @FXML
    public void handleLogout() {

        if (chatClient != null)
            chatClient.disconnect();

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "/com/nextalk/nextalk/login-view.fxml"));

            Stage stage =
                    (Stage) logoutButton.getScene().getWindow();

            stage.setScene(new Scene(loader.load(), 420, 520));
            stage.setResizable(false);

        } catch (Exception e) {

            System.out.println("Logout error: " + e.getMessage());
        }
    }
}