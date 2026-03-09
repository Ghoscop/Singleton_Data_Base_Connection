module com.example.data_base_connection {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    // Abre o pacote principal (se tiver controllers ou utilidades)
    opens com.example.data_base_connection to javafx.fxml;

    // Abre o pacote que contém MainApp para JavaFX Graphics (Application precisa disso)
    opens com.example.data_base_connection.app to javafx.fxml, javafx.graphics;

    // Exports apenas se outros módulos precisarem usar suas classes
    exports com.example.data_base_connection;
}
