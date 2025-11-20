module co.edu.poli.parcialfx {
    requires javafx.controls;
    requires javafx.fxml;

    // Para cargar FXML
    opens co.edu.poli.vista to javafx.fxml;

    // Para permitir que JavaFX use el controlador
    opens co.edu.poli.controlador to javafx.fxml;

    // Para permitir que JavaFX lea getters en Vehiculo
    opens co.edu.poli.modelo to javafx.base;

    exports co.edu.poli.vista;
    exports co.edu.poli.controlador;
    exports co.edu.poli.modelo;
}
