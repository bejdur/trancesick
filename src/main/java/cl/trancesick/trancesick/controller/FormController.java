package cl.trancesick.trancesick.controller;

import cl.trancesick.trancesick.model.ArticuloMusical;
import cl.trancesick.trancesick.model.Proveedor;
import cl.trancesick.trancesick.model.CD;
import cl.trancesick.trancesick.model.Vinilo;
import cl.trancesick.trancesick.model.Casete;
import cl.trancesick.trancesick.repository.Repository;
import cl.trancesick.trancesick.dao.PersistenciaException;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.util.List;

public class FormController {

    @FXML private Label lblTitulo;
    @FXML private Label lblMensaje;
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
    @FXML private Button btnGuardar;
    @FXML private ComboBox<Proveedor> cboProveedor;
    @FXML private CheckBox chkNuevoProveedor;
    @FXML private TextField txtRut;
    @FXML private TextField txtRazonSocial;
    @FXML private TextField txtTelefono;
    private ArticuloMusical enEdicion;
    private Repository repository;
    private boolean guardado;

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

    @FXML
    private void onGuardar() {
        try {
            validarCampos();
            Proveedor proveedor = obtenerProveedor();
            ArticuloMusical articulo = crearDesdeFormulario(proveedor);

            if (repository == null) {
                mostrarError("Repository no configurado");
                return;
            }

            if (enEdicion == null) {
                repository.registrar(articulo, chkNuevoProveedor.isSelected());
            } else {
                repository.actualizar(articulo, chkNuevoProveedor.isSelected());
            }

            guardado = true;
            Stage stage = (Stage) btnGuardar.getScene().getWindow();
            stage.close();
        } catch (PersistenciaException e) {
            mostrarError(e.getMessage());
        } catch (IllegalArgumentException e) {
            mostrarError(e.getMessage());
        }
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
        if (txtCodigo.getText().isBlank() || txtTitulo.getText().isBlank() ||
                txtArtista.getText().isBlank() || txtAnioLanzamiento.getText().isBlank()) {
            throw new IllegalArgumentException("Debe completar todos los campos generales");
        }

        if (cboTipo.getValue() == null) {
            throw new IllegalArgumentException("Debe seleccionar un tipo de artículo");
        }

        if ("CD".equals(cboTipo.getValue())) {
            if (txtCantidadDiscos.getText().isBlank() || cboTipoEdicion.getValue() == null) {
                throw new IllegalArgumentException("Debe completar los datos del CD");
            }

        } else if ("Vinilo".equals(cboTipo.getValue())) {

            if (cboTamanioPulgadas.getValue() == null || cboVelocidadRPM.getValue() == null) {
                throw new IllegalArgumentException("Debe completar los datos del vinilo");
            }

        } else if ("Casete".equals(cboTipo.getValue())) {
            if (txtDuracionMinutos.getText().isBlank() || cboTipoCinta.getValue() == null) {
                throw new IllegalArgumentException("Debe completar los datos del casete");
            }
        }

        if (chkNuevoProveedor.isSelected()) {
            if (txtRut.getText().isBlank() || txtRazonSocial.getText().isBlank() || txtTelefono.getText().isBlank()) {
                throw new IllegalArgumentException("Debe completar los datos del proveedor");
            }

        } else if (cboProveedor.getValue() == null) {
            throw new IllegalArgumentException("Debe seleccionar un proveedor");
        }
    }

    public void cargarProveedores(List<Proveedor> proveedores) {
        cboProveedor.getItems().setAll(proveedores);
    }

    public void cargarArticulo(ArticuloMusical articulo) {
        enEdicion = articulo;
        lblTitulo.setText("Editar artículo musical");
        btnGuardar.setText("Actualizar");
        txtCodigo.setText(articulo.getCodigo());
        txtTitulo.setText(articulo.getTitulo());
        txtArtista.setText(articulo.getArtista());
        txtAnioLanzamiento.setText(String.valueOf(articulo.getAnioLanzamiento()));
        cboEstado.setValue(articulo.getEstado());
        cboEstado.setDisable(false);
        txtCodigo.setEditable(false);
        cboTipo.setValue(articulo.getClass().getSimpleName());
        cboTipo.setDisable(true);
        chkNuevoProveedor.setSelected(false);
        cboProveedor.setValue(articulo.getProveedor());

        for (Proveedor proveedor : cboProveedor.getItems()) {
            if (proveedor.getRut().equals(articulo.getProveedor().getRut())) {
                cboProveedor.setValue(proveedor);
                break;
            }
        }

        if (articulo instanceof CD) {
            CD cd = (CD) articulo;
            txtCantidadDiscos.setText(String.valueOf(cd.getCantidadDiscos()));
            cboTipoEdicion.setValue(cd.getTipoEdicion());

        } else if (articulo instanceof Vinilo) {
            Vinilo vinilo = (Vinilo) articulo;
            cboTamanioPulgadas.setValue(vinilo.getTamanioPulgadas());
            cboVelocidadRPM.setValue(vinilo.getVelocidadRPM());

        } else if (articulo instanceof Casete) {
            Casete casete = (Casete) articulo;
            txtDuracionMinutos.setText(String.valueOf(casete.getDuracionMinutos()));
            cboTipoCinta.setValue(casete.getTipoCinta());
        }

        actualizarCamposPorTipo();
        actualizarCamposProveedor();
    }

    private Proveedor obtenerProveedor() {
        if (chkNuevoProveedor.isSelected()) {
            return new Proveedor(txtTelefono.getText(), txtRazonSocial.getText(), txtRut.getText());
        }
        return cboProveedor.getValue();
    }

    private ArticuloMusical crearDesdeFormulario(Proveedor proveedor) {
        String codigo = txtCodigo.getText().trim().toUpperCase();
        String titulo = txtTitulo.getText();
        String artista = txtArtista.getText();

        int anio = leerEntero(txtAnioLanzamiento.getText(), "El año de lanzamiento debe ser un número entero");
        ArticuloMusical articulo;

        if ("CD".equals(cboTipo.getValue())) {
            int cantidadDiscos = leerEntero(txtCantidadDiscos.getText(), "La cantidad de discos debe ser un número entero");

            articulo = new CD(codigo, titulo, artista, anio, proveedor,
                    cantidadDiscos, cboTipoEdicion.getValue());

        } else if ("Vinilo".equals(cboTipo.getValue())) {
            articulo = new Vinilo(codigo, titulo, artista, anio, proveedor,
                    cboTamanioPulgadas.getValue(), cboVelocidadRPM.getValue());

        } else if ("Casete".equals(cboTipo.getValue())) {
            int duracion = leerEntero(txtDuracionMinutos.getText(), "La duración debe ser un número entero");
            articulo = new Casete(codigo, titulo, artista, anio, proveedor,
                    duracion, cboTipoCinta.getValue());
        } else {
            throw new IllegalArgumentException("Tipo de artículo no válido");
        }
        if (enEdicion != null) {
            articulo.setEstado(cboEstado.getValue());
        }
        return articulo;
    }

    private int leerEntero(String texto, String mensajeError) {
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(mensajeError);
        }
    }

    public void setRepository(Repository repository) throws PersistenciaException {
        this.repository = repository;
        cargarProveedores(repository.obtenerProveedores());
    }

    public boolean isGuardado() {
        return guardado;
    }

    private void mostrarExito(String mensaje) {
        mostrarMensaje(mensaje, "mensaje-exito");
    }
    private void mostrarError(String mensaje) {
        mostrarMensaje(mensaje, "mensaje-error");
    }
    private void mostrarInfo(String mensaje) {
        mostrarMensaje(mensaje, "mensaje-info");
    }
    private void mostrarMensaje(String mensaje, String estilo) {
        lblMensaje.setText(mensaje);
        lblMensaje.getStyleClass().removeAll(
                "mensaje-error", "mensaje-exito", "mensaje-info"
        );
        lblMensaje.getStyleClass().add(estilo);
    }
}