package com.nextalk.nextalk.controller;

import javafx.scene.text.TextFlow;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Text;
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
    @FXML private Button sendButton;
    @FXML private Button logoutButton;

    private String currentUser = "User";
    private String currentRoom = "general";

    @FXML
    public void initialize() {
        // Auto scroll to bottom when new messages arrive
        messagesBox.heightProperty().addListener((obs, old, newVal) ->
                scrollPane.setVvalue(1.0)
        );

        // Send on Enter key
        messageInput.setOnKeyPressed(e -> {
            if (e.getCode().toString().equals("ENTER")) handleSend();
        });

        // Room switching
        generalRoom.setOnMouseClicked(e -> switchRoom("general", "General discussion for everyone"));
        techRoom.setOnMouseClicked(e -> switchRoom("tech-talk", "Tech discussions"));
        randomRoom.setOnMouseClicked(e -> switchRoom("random", "Random topics"));

        // Add some online users for now
        usersList.getItems().addAll("🟢 " + currentUser, "🟢 Rahul", "🟢 Priya");
    }

    public void setCurrentUser(String username) {
        this.currentUser = username;
        currentUserLabel.setText("👤 " + username);
        usersList.getItems().clear();
        usersList.getItems().addAll("🟢 " + username, "🟢 Rahul", "🟢 Priya");
    }

    @FXML
    public void handleSend() {
        String text = messageInput.getText().trim();
        if (text.isEmpty()) return;

        addMessage(currentUser, text, true);
        messageInput.clear();
    }

    private void switchRoom(String room, String desc) {
        currentRoom = room;
        roomTitleLabel.setText("# " + room);
        roomDescLabel.setText(desc);

        // Reset room styles
        String defaultStyle = "-fx-padding: 7 10; -fx-text-fill: #6B7280; -fx-cursor: hand;";
        String activeStyle = "-fx-padding: 7 10; -fx-background-color: #E0E7FF; " +
                "-fx-background-radius: 6; -fx-text-fill: #4F46E5; -fx-font-weight: bold; -fx-cursor: hand;";

        generalRoom.setStyle(defaultStyle);
        techRoom.setStyle(defaultStyle);
        randomRoom.setStyle(defaultStyle);

        switch (room) {
            case "general" -> generalRoom.setStyle(activeStyle);
            case "tech-talk" -> techRoom.setStyle(activeStyle);
            case "random" -> randomRoom.setStyle(activeStyle);
        }

        messagesBox.getChildren().clear();
    }

    public void addMessage(String sender, String text, boolean isMine) {
        HBox messageRow = new HBox();
        messageRow.setPadding(new Insets(2, 0, 2, 0));

        VBox bubble = new VBox(3);

        Label nameLabel = new Label(sender);
        nameLabel.setStyle("-fx-font-size: 11px; -fx-font-weight: bold; " +
                "-fx-text-fill: " + (isMine ? "#4F46E5;" : "#374151;"));

        Text msgText = new Text(text);
        msgText.setWrappingWidth(380);
        msgText.setStyle("-fx-font-size: 13px;");

        TextFlow flow = new TextFlow(msgText);

        bubble.getChildren().addAll(nameLabel, flow);

        if (isMine) {
            bubble.setStyle("-fx-background-color: #EEF2FF; -fx-background-radius: 10 0 10 10; " +
                    "-fx-padding: 8 12;");
            messageRow.setAlignment(Pos.CENTER_RIGHT);
        } else {
            bubble.setStyle("-fx-background-color: #F3F4F6; -fx-background-radius: 0 10 10 10; " +
                    "-fx-padding: 8 12;");
            messageRow.setAlignment(Pos.CENTER_LEFT);
        }

        messageRow.getChildren().add(bubble);
        messagesBox.getChildren().add(messageRow);
    }

    @FXML
    public void handleLogout() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/nextalk/nextalk/login-view.fxml")
            );
            Stage stage = (Stage) logoutButton.getScene().getWindow();
            stage.setScene(new Scene(loader.load(), 420, 520));
            stage.setResizable(false);
        } catch (Exception e) {
            System.out.println("Logout error: " + e.getMessage());
        }
    }
}