package pe.edu.upeu.ventasropa.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.util.Callback;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import pe.edu.upeu.ventasropa.enums.Estado;
import pe.edu.upeu.ventasropa.model.Cliente;
import pe.edu.upeu.ventasropa.service.ClienteServiceI;

@Controller
public class ClienteController {

    @FXML private TextField txtDni, txtNombres, txtApellidos, txtTelefono, txtEmail, txtDireccion, txtBuscar;
    @FXML private ComboBox<Estado> cbxEstado;
    @FXML private TableView<Cliente> tableView;
    @FXML private TableColumn<Cliente, String> dniCol, nombresCol, apellidosCol, telefonoCol, emailCol, direccionCol, estadoCol;
    private TableColumn<Cliente, Void> opcionesCol;

    ObservableList<Cliente> listaClientes;
    @Autowired ClienteServiceI cs;
    int indexE = -1;

    @FXML
    public void initialize() {
        cbxEstado.getItems().setAll(Estado.values());
        cbxEstado.setValue(Estado.ACTIVO);

        definirColumnas();
        listarClientes();
    }

    public void limpiarFormulario() {
        txtDni.setText("");
        txtNombres.setText("");
        txtApellidos.setText("");
        txtTelefono.setText("");
        txtEmail.setText("");
        txtDireccion.setText("");
        cbxEstado.setValue(Estado.ACTIVO);
        indexE = -1;
    }

    @FXML
    public void guardarCliente() {
        if (validarCampos()) {
            Cliente c = new Cliente();
            c.setDni(new SimpleStringProperty(txtDni.getText()));
            c.setNombres(new SimpleStringProperty(txtNombres.getText()));
            c.setApellidos(new SimpleStringProperty(txtApellidos.getText()));
            c.setTelefono(new SimpleStringProperty(txtTelefono.getText()));
            c.setEmail(new SimpleStringProperty(txtEmail.getText()));
            c.setDireccion(new SimpleStringProperty(txtDireccion.getText()));
            c.setEstado(cbxEstado.getSelectionModel().getSelectedItem());

            if (indexE == -1) {
                cs.save(c);
                mostrarAlerta("Éxito", "Cliente guardado correctamente", Alert.AlertType.INFORMATION);
            } else {
                cs.update(c, indexE);
                mostrarAlerta("Éxito", "Cliente actualizado correctamente", Alert.AlertType.INFORMATION);
                indexE = -1;
            }

            limpiarFormulario();
            listarClientes();
        }
    }

    @FXML
    public void buscarCliente() {
        String termino = txtBuscar.getText().trim();
        if (!termino.isEmpty()) {
            var clientes = cs.buscarPorNombre(termino);
            listaClientes = FXCollections.observableArrayList(clientes);
            tableView.setItems(listaClientes);
        } else {
            listarClientes();
        }
    }

    @FXML
    public void buscarPorDni() {
        String dni = txtDni.getText().trim();
        if (!dni.isEmpty()) {
            Cliente cliente = cs.buscarPorDni(dni);
            if (cliente != null) {
                txtNombres.setText(cliente.getNombres().getValue());
                txtApellidos.setText(cliente.getApellidos().getValue());
                txtTelefono.setText(cliente.getTelefono().getValue());
                txtEmail.setText(cliente.getEmail().getValue());
                txtDireccion.setText(cliente.getDireccion().getValue());
                cbxEstado.setValue(cliente.getEstado());
                mostrarAlerta("Encontrado", "Cliente encontrado", Alert.AlertType.INFORMATION);
            } else {
                mostrarAlerta("No encontrado", "No se encontró cliente con ese DNI", Alert.AlertType.WARNING);
            }
        }
    }

    private boolean validarCampos() {
        if (txtDni.getText().trim().isEmpty() ||
                txtNombres.getText().trim().isEmpty() ||
                txtApellidos.getText().trim().isEmpty()) {
            mostrarAlerta("Error", "DNI, Nombres y Apellidos son obligatorios", Alert.AlertType.ERROR);
            return false;
        }
        return true;
    }

    public void definirColumnas() {
        dniCol.setCellValueFactory(cellData -> cellData.getValue().getDni());
        nombresCol.setCellValueFactory(cellData -> cellData.getValue().getNombres());
        apellidosCol.setCellValueFactory(cellData -> cellData.getValue().getApellidos());
        telefonoCol.setCellValueFactory(cellData -> cellData.getValue().getTelefono());
        emailCol.setCellValueFactory(cellData -> cellData.getValue().getEmail());
        direccionCol.setCellValueFactory(cellData -> cellData.getValue().getDireccion());
        estadoCol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getEstado().toString()));

        agregarAccionBotones();
    }

    public void agregarAccionBotones() {
        opcionesCol = new TableColumn<>("Opciones");
        opcionesCol.setPrefWidth(200);

        Callback<TableColumn<Cliente, Void>, TableCell<Cliente, Void>> cellFactory = param -> new TableCell<>() {
            private final Button editarBtn = new Button("Editar");
            private final Button eliminarBtn = new Button("Eliminar");

            {
                editarBtn.setOnAction(event -> {
                    Cliente c = getTableView().getItems().get(getIndex());
                    editarDatos(c, getIndex());
                });
                eliminarBtn.setOnAction(event -> {
                    eliminarCliente(getIndex());
                });
            }

            @Override
            public void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    HBox hbox = new HBox(editarBtn, eliminarBtn);
                    hbox.setSpacing(10);
                    setGraphic(hbox);
                }
            }
        };

        opcionesCol.setCellFactory(cellFactory);
        tableView.getColumns().add(opcionesCol);
    }

    public void listarClientes() {
        listaClientes = FXCollections.observableArrayList(cs.findAll());
        tableView.setItems(listaClientes);
    }

    public void eliminarCliente(int index) {
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText("¿Está seguro de eliminar este cliente?");
        confirmacion.setContentText("Esta acción no se puede deshacer");

        if (confirmacion.showAndWait().get() == ButtonType.OK) {
            cs.delete(index);
            listarClientes();
            mostrarAlerta("Éxito", "Cliente eliminado correctamente", Alert.AlertType.INFORMATION);
        }
    }

    public void editarDatos(Cliente c, int index) {
        txtDni.setText(c.getDni().getValue());
        txtNombres.setText(c.getNombres().getValue());
        txtApellidos.setText(c.getApellidos().getValue());
        txtTelefono.setText(c.getTelefono().getValue());
        txtEmail.setText(c.getEmail().getValue());
        txtDireccion.setText(c.getDireccion().getValue());
        cbxEstado.setValue(c.getEstado());
        indexE = index;
    }

    private void mostrarAlerta(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}