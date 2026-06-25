package com.nextalk.nextalk;

import com.nextalk.nextalk.database.DatabaseManager;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        // Initialize database first
        DatabaseManager.initialize();

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/com/nextalk/nextalk/login-view.fxml")
        );
        Scene scene = new Scene(loader.load(), 420, 520);
        stage.setTitle("NexTalk");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}