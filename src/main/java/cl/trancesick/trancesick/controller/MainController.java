package cl.trancesick.trancesick.controller;

import cl.trancesick.trancesick.model.ArticuloMusical;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;

public class MainController {
    @FXML private TextField txtBuscar;
    @FXML private TableView<ArticuloMusical> tblArticulos;
    @FXML private Button btnRegistrar;
    @FXML private Button btnEditar;
    @FXML private Button btnEliminar;
    @FXML private TableColumn<ArticuloMusical, String> colCodigo;
    @FXML private TableColumn<ArticuloMusical, String> colTitulo;
    @FXML private TableColumn<ArticuloMusical, String> colArtista;
    @FXML private TableColumn<ArticuloMusical, String> colTipo;
    @FXML private TableColumn<ArticuloMusical, String> colProveedor;
    @FXML private TableColumn<ArticuloMusical, String> colEstado;
    @FXML private TableColumn<ArticuloMusical, Integer> colValor;

    @FXML
    private void initialize() {
        colCodigo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCodigo()));
        colTitulo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTitulo()));
        colArtista.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getArtista()));
        colTipo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getClass().getSimpleName()));
        colProveedor.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getProveedor().getRazonSocial()));
        colEstado.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEstado()));
        colValor.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().calcularPrecio()));
    }
    @FXML
    private void onRegistrar() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/cl/trancesick/trancesick/form-view.fxml"));
            Stage stage = new Stage();
            stage.setTitle("Registrar artículo musical");
            stage.setScene(new Scene(loader.load()));
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();
        } catch (IOException e) {
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setContentText("No se pudo abrir el formulario");
            alerta.showAndWait();
        }
    }



}