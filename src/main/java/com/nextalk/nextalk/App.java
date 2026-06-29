package com.nextalk.nextalk;

import com.nextalk.nextalk.database.DatabaseManager;
import com.nextalk.nextalk.server.Server;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.net.ServerSocket;

public class App extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        // Only initialize DB and start server if port is free
        if (isPortFree(5000)) {
            DatabaseManager.initialize();
            Server.start();
        } else {
            // Still initialize DB connection for this instance
            DatabaseManager.initialize();
        }

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/com/nextalk/nextalk/login-view.fxml")
        );
        Scene scene = new Scene(loader.load(), 420, 520);
        stage.setTitle("NexTalk");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    private boolean isPortFree(int port) {
        try (ServerSocket ss = new ServerSocket(port)) {
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}