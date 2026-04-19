package com.mycompany.task_1;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import java.io.IOException;

public class App extends Application {
    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {
        scene = new Scene(loadFXML("primary"), 400, 650);
        stage.setScene(scene);
        
        String iconUrl = "https://imgs.search.brave.com/VaAUv4xFDcFxgKDcdc40zOofh_CrHCqdzPQcVuqXel8/rs:fit:500:0:1:0/g:ce/aHR0cHM6Ly90NC5m/dGNkbi5uZXQvanBn/LzE0LzA4LzAxLzA1/LzM2MF9GXzE0MDgw/MTA1NjBfenJnV1BX/c1JhUkxaSWtRTzFV/Zng4dzZjb0N1aWww/NlUuanBn";
        try {
            stage.getIcons().add(new Image(iconUrl));
        } catch (Exception e) {
            System.out.println("Icon not found.");
        }

        stage.setTitle("Calculator");
        stage.show();
    }

    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }
}