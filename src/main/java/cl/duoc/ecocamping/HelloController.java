
package cl.duoc.ecocamping;

import cl.duoc.ecocamping.model.Arriendo;
import cl.duoc.ecocamping.model.Descontable;
import cl.duoc.ecocamping.repository.ArriendoRepository;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.*;


public class HelloController {

    @FXML
    private TextField txtBuscar;

    @FXML
    private TableView<Arriendo> tablaArriendos;

    @FXML
    private TableColumn<Arriendo, String> colCodigo;

    @FXML
    private TableColumn<Arriendo, String> colTipo;

    @FXML
    private TableColumn<Arriendo, String> colCliente;

    @FXML
    private TableColumn<Arriendo, String> colEstado;

    @FXML
    private TableColumn<Arriendo, String> colTotal;

    private ArriendoRepository repository;

    // CONFIGURAMOS LAS COLUMNAS DE LA TABLA
    @FXML
    public void initialize() {

        colCodigo.setCellValueFactory(dato ->
                new SimpleStringProperty(dato.getValue().getCodigo()));

        colTipo.setCellValueFactory(dato ->
                new SimpleStringProperty(
                        dato.getValue().getClass().getSimpleName()));

        colCliente.setCellValueFactory(dato ->
                new SimpleStringProperty(
                        dato.getValue().getCliente().getNombreCompleto()));

        colEstado.setCellValueFactory(dato ->
                new SimpleStringProperty(dato.getValue().getEstado()));

        colTotal.setCellValueFactory(dato -> {
            Arriendo arriendo = dato.getValue();

            double total = arriendo.calcularCosto();

            if (arriendo instanceof Descontable) {
                total -= ((Descontable) arriendo).calcularDescuento();
            }

            return new SimpleStringProperty(String.format("$%.0f", total));
        });

        // BUSQUEDA EN TIEMPO REAL
        txtBuscar.textProperty().addListener(
                (observable, anterior, nuevo) -> cargarTabla());
    }

    // RECIBIMOS EL REPOSITORY
    public void setRepository(ArriendoRepository repository) {
        this.repository = repository;
        cargarTabla();
    }

    // CARGAMOS LOS ARRIENDOS
    private void cargarTabla() {

        if (repository == null) {
            return;
        }

        tablaArriendos.getItems().clear();

        String buscar = txtBuscar.getText().toLowerCase();

        for (Arriendo arriendo : repository.obtenerTodos()) {

            if (arriendo.getCodigo().toLowerCase().contains(buscar)
                    || arriendo.getCliente().getNombreCompleto()
                    .toLowerCase().contains(buscar)) {

                tablaArriendos.getItems().add(arriendo);
            }
        }
    }
    // ELIMINAR UN ARRIENDO
    @FXML
    private void eliminarArriendo() {
        Arriendo seleccionado = tablaArriendos
                .getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarMensaje("Seleccione un arriendo");
            return;
        }

        if (seleccionado.getEstado().equals("Devuelto")) {
            mostrarMensaje("No se puede eliminar un arriendo devuelto");
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminacion");
        confirmacion.setHeaderText("Desea eliminar el arriendo?");

        if (confirmacion.showAndWait().orElse(ButtonType.CANCEL)
                == ButtonType.OK) {
            try {
                repository.eliminar(seleccionado.getCodigo());
                cargarTabla();
            } catch (RuntimeException e) {
                mostrarMensaje(e.getMessage());
            }
        }
    }

    // AVANZAR ESTADO DEL ARRIENDO
    @FXML
    private void avanzarEstado() {
        Arriendo seleccionado = tablaArriendos
                .getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarMensaje("Seleccione un arriendo");
            return;
        }

        try {
            seleccionado.avanzarEstado();
            repository.actualizar(seleccionado);
            cargarTabla();
        } catch (RuntimeException e) {
            mostrarMensaje(e.getMessage());
            cargarTabla();
        }
    }

    // MOSTRAR MENSAJES AL USUARIO
    private void mostrarMensaje(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("EcoCamping");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}