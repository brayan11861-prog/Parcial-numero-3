package co.edu.poli.controlador;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.cell.PropertyValueFactory;

import co.edu.poli.modelo.VehiculoUI;

public class Controlador {

    @FXML private TableView<VehiculoUI> Tabla;

    @FXML private TableColumn<VehiculoUI, String> columnaPlaca;
    @FXML private TableColumn<VehiculoUI, String> columnaConductor;
    @FXML private TableColumn<VehiculoUI, String> columnaColor;
    @FXML private TableColumn<VehiculoUI, String> columnaTipo;

    @FXML private Button btt1; 
    @FXML private Button btt2; 
    @FXML private Button btt3; 
    @FXML private Button btt4; 

    @FXML private RadioButton bus;
    @FXML private RadioButton camion;

    @FXML private TextField txf1; 
    @FXML private TextField txf2; 
    @FXML private TextField txf3; 

    private ObservableList<VehiculoUI> listaVehiculos = FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        // Enlazar columnas con los atributos EXACTOS de VehiculoUI
        columnaPlaca.setCellValueFactory(new PropertyValueFactory<>("placa"));
        columnaConductor.setCellValueFactory(new PropertyValueFactory<>("conductor"));
        columnaColor.setCellValueFactory(new PropertyValueFactory<>("color"));
        columnaTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));

        // Asignar la lista a la tabla
        Tabla.setItems(listaVehiculos);
    }

    @FXML
    private void agregar() {

        String placa = txf1.getText();
        String conductor = txf2.getText();
        String color = txf3.getText();
        String tipo = bus.isSelected() ? "Bus" : camion.isSelected() ? "Camion" : "Sin tipo";

        VehiculoUI v = new VehiculoUI(placa, conductor, color, tipo);

        listaVehiculos.add(v);
        Tabla.refresh();
        limpiar();
    }

    @FXML
    private void eliminar() {
        VehiculoUI seleccionado = Tabla.getSelectionModel().getSelectedItem();
        if (seleccionado != null) {
            listaVehiculos.remove(seleccionado);
            Tabla.refresh();
        }
    }

    @FXML
    private void buscar() {
        String placaBuscada = txf1.getText();

        for (VehiculoUI v : listaVehiculos) {
            if (v.getPlaca().equalsIgnoreCase(placaBuscada)) {
                Tabla.getSelectionModel().select(v);
                Tabla.scrollTo(v);
                return;
            }
        }
    }

    @FXML
    private void editar() {

        VehiculoUI seleccionado = Tabla.getSelectionModel().getSelectedItem();
        if (seleccionado == null) return;

        seleccionado.setPlaca(txf1.getText());
        seleccionado.setConductor(txf2.getText());
        seleccionado.setColor(txf3.getText());
        seleccionado.setTipo(bus.isSelected() ? "Bus" : camion.isSelected() ? "Camion" : "Sin tipo");

        Tabla.refresh();
        limpiar();
    }

    private void limpiar() {
        txf1.clear();
        txf2.clear();
        txf3.clear();
        bus.setSelected(false);
        camion.setSelected(false);
    }
}
