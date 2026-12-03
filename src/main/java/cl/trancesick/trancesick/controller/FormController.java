package cl.trancesick.trancesick.controller;

import cl.trancesick.trancesick.model.Proveedor;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class FormController {
    @FXML private TextField txtDuracionMinutos;
    @FXML private TextField txtCantidadDiscos;
    @FXML private TextField txtCodigo;
    @FXML private TextField txtTitulo;
    @FXML private TextField txtArtista;
    @FXML private TextField txtAnioLanzamiento;
    @FXML private ComboBox<String> cboTipo;
    @FXML private ComboBox<String> cboEstado;
    @FXML private ComboBox<String> cboTipoEdicion;
    @FXML private ComboBox<Integer> cboTamanioPulgadas;
    @FXML private ComboBox<Integer> cboVelocidadRPM;
    @FXML private ComboBox<String> cboTipoCinta;
    @FXML private Button btnCancelar;
    @FXML private ComboBox<Proveedor> cboProveedor;
    @FXML private CheckBox chkNuevoProveedor;
    @FXML private TextField txtRut;
    @FXML private TextField txtRazonSocial;
    @FXML private TextField txtTelefono;


    @FXML
    private void initialize() {
        chkNuevoProveedor.selectedProperty().addListener((obs, anterior, actual) -> actualizarCamposProveedor());
        cboTipo.valueProperty().addListener((obs, anterior, actual) -> actualizarCamposPorTipo());
        cboTipo.getItems().addAll("CD", "Vinilo", "Casete");
        cboEstado.getItems().addAll("En catálogo", "Reservado", "Pagado", "Entregado");
        cboEstado.setValue("En catálogo");
        cboEstado.setDisable(true);
        cboTipoEdicion.getItems().addAll("Estándar", "Deluxe", "Remasterizada");
        cboTamanioPulgadas.getItems().addAll(7, 10, 12);
        cboVelocidadRPM.getItems().addAll(33, 45, 78);
        cboTipoCinta.getItems().addAll("Normal", "Cromo", "Metal");

        actualizarCamposPorTipo();
        actualizarCamposProveedor();
    }
    @FXML
    private void onCancelar() {
        Stage stage = (Stage) btnCancelar.getScene().getWindow();
        stage.close();
    }
    private void actualizarCamposPorTipo() {
        boolean esCD = "CD".equals(cboTipo.getValue());
        boolean esVinilo = "Vinilo".equals(cboTipo.getValue());
        boolean esCasete = "Casete".equals(cboTipo.getValue());

        txtCantidadDiscos.setDisable(!esCD);
        cboTipoEdicion.setDisable(!esCD);
        cboTamanioPulgadas.setDisable(!esVinilo);
        cboVelocidadRPM.setDisable(!esVinilo);
        txtDuracionMinutos.setDisable(!esCasete);
        cboTipoCinta.setDisable(!esCasete);
    }
    private void actualizarCamposProveedor() {
        boolean nuevoProveedor = chkNuevoProveedor.isSelected();

        cboProveedor.setDisable(nuevoProveedor);
        txtRut.setDisable(!nuevoProveedor);
        txtRazonSocial.setDisable(!nuevoProveedor);
        txtTelefono.setDisable(!nuevoProveedor);
    }
    private void validarCampos() {
        if (txtCodigo.getText().isBlank() ||
                txtTitulo.getText().isBlank() ||
                txtArtista.getText().isBlank() ||
                txtAnioLanzamiento.getText().isBlank()) {

            throw new IllegalArgumentException("Debe completar todos los campos generales");
        }

        if (cboTipo.getValue() == null) {
            throw new IllegalArgumentException("Debe seleccionar un tipo de artículo");
        }
    }
}