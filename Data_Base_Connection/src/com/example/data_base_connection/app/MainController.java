package com.example.data_base_connection.app;

import com.example.data_base_connection.database.DataBaseConnection;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;

public class MainController {

    @FXML
    private Text StatusLabel;

    @FXML
    public void conectar(ActionEvent actionEvent) {
        DataBaseConnection db = DataBaseConnection.getInstance();

        if (db.getConnection() != null) {
            StatusLabel.setText("Conectado com sucesso!");
            StatusLabel.setFill(Color.GREEN);
        } else {
            StatusLabel.setText("Erro na conexão.");
            StatusLabel.setFill(Color.RED);
        }
    }
}
