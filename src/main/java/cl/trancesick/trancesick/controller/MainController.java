package cl.trancesick.trancesick.controller;

import cl.trancesick.trancesick.model.ArticuloMusical;
import cl.trancesick.trancesick.repository.Repository;
import cl.trancesick.trancesick.dao.PersistenciaException;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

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
    @FXML private Label lblMensaje;
    private final Repository repository = new Repository();
    private List<ArticuloMusical> articulos = new ArrayList<>();

    @FXML
    private void initialize() {
        colCodigo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCodigo()));
        colTitulo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTitulo()));
        colArtista.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getArtista()));
        colTipo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getClass().getSimpleName()));
        colProveedor.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getProveedor().getRazonSocial()));
        colEstado.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEstado()));
        colValor.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().calcularPrecio()));

        txtBuscar.textProperty().addListener((obs, anterior, actual) -> filtrarArticulos());
        configurarFilas();

        try {
            cargarTabla();
        } catch (PersistenciaException e) {
            mostrarMensaje(e.getMessage(), "mensaje-error");
        }
    }
    @FXML
    private void onRegistrar() {
        abrirFormulario(null);
    }

    @FXML
    private void onEditar() {
        ArticuloMusical articulo = tblArticulos.getSelectionModel().getSelectedItem();

        if (articulo == null) {
            mostrarMensaje("Debe seleccionar un artículo", "mensaje-info");
        } else {
            abrirFormulario(articulo);
        }
    }

    @FXML
    private void onEliminar() {
        ArticuloMusical articulo = tblArticulos.getSelectionModel().getSelectedItem();

        if (articulo == null) {
            mostrarMensaje("Debe seleccionar un artículo", "mensaje-info");
            return;
        }

        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        alerta.setTitle("Eliminar artículo");
        alerta.setContentText("¿Desea eliminar el artículo " + articulo.getCodigo() + "?");

        if (alerta.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            try {
                repository.eliminar(articulo.getCodigo());
                cargarTabla();
                mostrarMensaje("Artículo eliminado correctamente", "mensaje-exito");
            } catch (PersistenciaException e) {
                mostrarMensaje(e.getMessage(), "mensaje-error");
            }
        }
    }

    private void abrirFormulario(ArticuloMusical articulo) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/cl/trancesick/trancesick/form-view.fxml"));
            Stage stage = new Stage();
            stage.setTitle("Registrar artículo musical");
            stage.setScene(new Scene(loader.load()));

            FormController controller = loader.getController();
            controller.setRepository(repository);

            if (articulo != null) {
                stage.setTitle("Editar artículo musical");
                controller.cargarArticulo(articulo);
            }

            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();

            if (controller.isGuardado()) {
                cargarTabla();
                mostrarMensaje("Artículo guardado correctamente", "mensaje-exito");
            }
        } catch (IOException e) {
            mostrarMensaje("No se pudo abrir el formulario", "mensaje-error");
        } catch (PersistenciaException e) {
            mostrarMensaje(e.getMessage(), "mensaje-error");
        }
    }

    private void cargarTabla() throws PersistenciaException {
        articulos = repository.obtenerArticulos();
        filtrarArticulos();
    }

    private void filtrarArticulos() {
        String busqueda = txtBuscar.getText().trim().toLowerCase();
        List<ArticuloMusical> articulosFiltrados = new ArrayList<>();

        for (ArticuloMusical articulo : articulos) {
            if (articulo.getCodigo().toLowerCase().contains(busqueda) ||
                    articulo.getProveedor().getRazonSocial().toLowerCase().contains(busqueda) ||
                    articulo.getProveedor().getRut().toLowerCase().contains(busqueda)) {
                articulosFiltrados.add(articulo);
            }
        }

        tblArticulos.getItems().setAll(articulosFiltrados);
    }

    private void configurarFilas() {
        tblArticulos.setRowFactory(tabla -> new TableRow<ArticuloMusical>() {
            @Override
            protected void updateItem(ArticuloMusical articulo, boolean empty) {
                super.updateItem(articulo, empty);

                getStyleClass().removeAll(
                        "estado-catalogo", "estado-reservado", "estado-pagado", "estado-entregado"
                );

                if (!empty && articulo != null) {
                    if ("En catálogo".equals(articulo.getEstado())) {
                        getStyleClass().add("estado-catalogo");
                    } else if ("Reservado".equals(articulo.getEstado())) {
                        getStyleClass().add("estado-reservado");
                    } else if ("Pagado".equals(articulo.getEstado())) {
                        getStyleClass().add("estado-pagado");
                    } else if ("Entregado".equals(articulo.getEstado())) {
                        getStyleClass().add("estado-entregado");
                    }
                }
            }
        });
    }

    private void mostrarMensaje(String mensaje, String estilo) {
        lblMensaje.setText(mensaje);
        lblMensaje.getStyleClass().removeAll(
                "mensaje-error", "mensaje-exito", "mensaje-info"
        );
        lblMensaje.getStyleClass().add(estilo);
    }
}