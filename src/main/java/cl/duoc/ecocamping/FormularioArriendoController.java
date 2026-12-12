
package cl.duoc.ecocamping;

import cl.duoc.ecocamping.model.Cliente;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import cl.duoc.ecocamping.model.Arriendo;
import cl.duoc.ecocamping.model.Carpa;
import cl.duoc.ecocamping.model.SacoDormir;
import cl.duoc.ecocamping.repository.ArriendoRepository;

public class FormularioArriendoController {

    @FXML
    private TextField txtCodigo;

    @FXML
    private TextField txtMarca;

    @FXML
    private TextField txtModelo;

    @FXML
    private TextField txtDias;

    @FXML
    private ComboBox<String> cmbTipo;

    @FXML
    private TextField txtCapacidad;

    @FXML
    private CheckBox chkImpermeable;

    @FXML
    private TextField txtTemperatura;

    @FXML
    private ComboBox<String> cmbMaterial;

    @FXML
    private ComboBox<Cliente> cmbCliente;

    @FXML
    private CheckBox chkNuevoCliente;

    @FXML
    private TextField txtCodigoCliente;

    @FXML
    private TextField txtNombreCliente;

    @FXML
    private TextField txtTelefono;

    // CONFIGURAMOS LAS OPCIONES DEL FORMULARIO
    @FXML
    public void initialize() {

        cmbTipo.getItems().addAll("Carpa", "SacoDormir");
        cmbMaterial.getItems().addAll("Sintetico", "Pluma");

        cmbTipo.valueProperty().addListener(
                (observable, anterior, nuevo) -> cambiarTipo());

        chkNuevoCliente.selectedProperty().addListener(
                (observable, anterior, nuevo) -> cambiarCliente());
    }

    // HABILITAMOS LOS CAMPOS SEGUN EL TIPO
    private void cambiarTipo() {

        boolean esCarpa = "Carpa".equals(cmbTipo.getValue());
        boolean esSaco = "SacoDormir".equals(cmbTipo.getValue());

        txtCapacidad.setDisable(!esCarpa);
        chkImpermeable.setDisable(!esCarpa);

        txtTemperatura.setDisable(!esSaco);
        cmbMaterial.setDisable(!esSaco);
    }

    // HABILITAMOS EL REGISTRO DE CLIENTES
    private void cambiarCliente() {

        boolean nuevo = chkNuevoCliente.isSelected();

        cmbCliente.setDisable(nuevo);
        txtCodigoCliente.setDisable(!nuevo);
        txtNombreCliente.setDisable(!nuevo);
        txtTelefono.setDisable(!nuevo);
    }

    // CERRAMOS EL FORMULARIO
    @FXML
    private void cancelar() {
        Stage ventana = (Stage) txtCodigo.getScene().getWindow();
        ventana.close();
    }
    private ArriendoRepository repository;

    // CARGAMOS LOS CLIENTES DE MYSQL
    public void setRepository(ArriendoRepository repository) {
        this.repository = repository;
        cmbCliente.getItems().setAll(repository.obtenerClientes());
    }

    // GUARDAMOS EL ARRIENDO
    @FXML
    private void guardar() {
        try {
            Cliente cliente;

            if (chkNuevoCliente.isSelected()) {
                cliente = new Cliente(
                        txtCodigoCliente.getText(),
                        txtNombreCliente.getText(),
                        txtTelefono.getText());
            } else {
                cliente = cmbCliente.getValue();
            }

            if (cliente == null) {
                throw new IllegalArgumentException(
                        "Seleccione un cliente");
            }

            int dias = Integer.parseInt(txtDias.getText());

            Arriendo arriendo;

            if ("Carpa".equals(cmbTipo.getValue())) {
                arriendo = new Carpa(
                        cliente,
                        dias,
                        txtModelo.getText(),
                        txtMarca.getText(),
                        txtCodigo.getText(),
                        Integer.parseInt(txtCapacidad.getText()),
                        chkImpermeable.isSelected());

            } else if ("SacoDormir".equals(cmbTipo.getValue())) {
                arriendo = new SacoDormir(
                        cliente,
                        dias,
                        txtModelo.getText(),
                        txtMarca.getText(),
                        txtCodigo.getText(),
                        Integer.parseInt(txtTemperatura.getText()),
                        cmbMaterial.getValue());

            } else {
                throw new IllegalArgumentException(
                        "Seleccione el tipo de arriendo");
            }

            if (chkNuevoCliente.isSelected()) {
                repository.insertarCliente(cliente);
            }

            if (arriendoEditar == null) {
                repository.insertar(arriendo);
            } else {
                if (arriendoEditar.getEstado().equals("Arrendado")) {
                    arriendo.avanzarEstado();
                }

                repository.actualizar(arriendo);
            }

            cancelar();

        } catch (NumberFormatException e) {
            mostrarError("Ingrese valores numericos validos");
        } catch (RuntimeException e) {
            mostrarError(e.getMessage());
        }
    }

    // MOSTRAMOS LOS ERRORES DEL FORMULARIO
    private void mostrarError(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setTitle("EcoCamping");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
    private Arriendo arriendoEditar;

    // CARGAMOS LOS DATOS DEL ARRIENDO
    public void cargarArriendo(Arriendo arriendo) {
        arriendoEditar = arriendo;

        txtCodigo.setText(arriendo.getCodigo());
        txtCodigo.setEditable(false);

        txtMarca.setText(arriendo.getMarca());
        txtModelo.setText(arriendo.getModelo());
        txtDias.setText(String.valueOf(arriendo.getCantidadDias()));

        if (arriendo instanceof Carpa) {
            Carpa carpa = (Carpa) arriendo;

            cmbTipo.setValue("Carpa");
            txtCapacidad.setText(
                    String.valueOf(carpa.getCapacidadPersonas()));
            chkImpermeable.setSelected(carpa.isImpermeable());

        } else if (arriendo instanceof SacoDormir) {
            SacoDormir saco = (SacoDormir) arriendo;

            cmbTipo.setValue("SacoDormir");
            txtTemperatura.setText(
                    String.valueOf(saco.getTemperaturaMinima()));
            cmbMaterial.setValue(saco.getMaterial());
        }

        cmbTipo.setDisable(true);

        for (Cliente cliente : cmbCliente.getItems()) {
            if (cliente.getCodigo().equals(
                    arriendo.getCliente().getCodigo())) {
                cmbCliente.setValue(cliente);
                break;
            }
        }
    }
}