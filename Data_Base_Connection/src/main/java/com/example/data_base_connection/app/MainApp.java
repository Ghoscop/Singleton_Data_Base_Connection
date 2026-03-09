package com.example.data_base_connection.app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;

//Um sistema Java precisa acessar um banco de dados relacional.
//Para evitar múltiplas conexões abertas desnecessariamente, deve existir apenas uma instância de conexão compartilhada por toda a aplicação.

public class MainApp extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/data_base_connection/view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(),400, 300);
        stage.setTitle("Data Base Connection!");
        stage.isAlwaysOnTop();
        stage.resizableProperty().setValue(false);
        stage.getIcons().add(new Image(getClass().getResource("/com/example/data_base_connection/icon.png").openStream()));
        stage.setScene(scene);
        stage.show();

    }
}
