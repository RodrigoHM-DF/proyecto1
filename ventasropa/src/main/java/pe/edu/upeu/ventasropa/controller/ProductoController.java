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
import pe.edu.upeu.ventasropa.enums.Categoria;
import pe.edu.upeu.ventasropa.enums.Estado;
import pe.edu.upeu.ventasropa.enums.Talla;
import pe.edu.upeu.ventasropa.model.Producto;
import pe.edu.upeu.ventasropa.service.ProductoServiceI;

@Controller
public class ProductoController {

    @FXML private TextField txtCodigo, txtNombre, txtDescripcion, txtPrecio, txtStock, txtMarca, txtColor, txtBuscar;
    @FXML private ComboBox<Categoria> cbxCategoria;
    @FXML private ComboBox<Talla> cbxTalla;
    @FXML private ComboBox<Estado> cbxEstado;
    @FXML private TableView<Producto> tableView;
    @FXML private TableColumn<Producto, String> codigoCol, nombreCol, descripcionCol, precioCol, stockCol, categoriaCol, tallaCol, marcaCol, colorCol, estadoCol;
    private TableColumn<Producto, Void> opcionesCol;

    ObservableList<Producto> listaProductos;
    @Autowired ProductoServiceI ps;
    int indexE = -1;

    @FXML
    public void initialize() {
        cbxCategoria.getItems().setAll(Categoria.values());
        cbxTalla.getItems().setAll(Talla.values());
        cbxEstado.getItems().setAll(Estado.values());
        cbxEstado.setValue(Estado.ACTIVO);

        definirColumnas();
        listarProductos();
    }

    public void limpiarFormulario() {
        txtCodigo.setText("");
        txtNombre.setText("");
        txtDescripcion.setText("");
        txtPrecio.setText("");
        txtStock.setText("");
        txtMarca.setText("");
        txtColor.setText("");
        cbxCategoria.setValue(null);
        cbxTalla.setValue(null);
        cbxEstado.setValue(Estado.ACTIVO);
        indexE = -1;
    }

    @FXML
    public void guardarProducto() {
        try {
            Producto p = new Producto();
            p.setCodigo(new SimpleStringProperty(txtCodigo.getText()));
            p.setNombre(new SimpleStringProperty(txtNombre.getText()));
            p.setDescripcion(new SimpleStringProperty(txtDescripcion.getText()));
            p.setPrecio(new javafx.beans.property.SimpleDoubleProperty(Double.parseDouble(txtPrecio.getText())));
            p.setStock(new javafx.beans.property.SimpleIntegerProperty(Integer.parseInt(txtStock.getText())));
            p.setCategoria(cbxCategoria.getSelectionModel().getSelectedItem());
            p.setTalla(cbxTalla.getSelectionModel().getSelectedItem());
            p.setMarca(new SimpleStringProperty(txtMarca.getText()));
            p.setColor(new SimpleStringProperty(txtColor.getText()));
            p.setEstado(cbxEstado.getSelectionModel().getSelectedItem());

            if (indexE == -1) {
                ps.save(p);
                mostrarAlerta("Éxito", "Producto guardado correctamente", Alert.AlertType.INFORMATION);
            } else {
                ps.update(p, indexE);
                mostrarAlerta("Éxito", "Producto actualizado correctamente", Alert.AlertType.INFORMATION);
                indexE = -1;
            }

            limpiarFormulario();
            listarProductos();
        } catch (NumberFormatException e) {
            mostrarAlerta("Error", "Por favor ingrese valores numéricos válidos", Alert.AlertType.ERROR);
        }
    }

    @FXML
    public void buscarProducto() {
        String termino = txtBuscar.getText().trim();
        if (!termino.isEmpty()) {
            var productos = ps.buscarPorNombre(termino);
            listaProductos = FXCollections.observableArrayList(productos);
            tableView.setItems(listaProductos);
        } else {
            listarProductos();
        }
    }

    public void definirColumnas() {
        codigoCol.setCellValueFactory(cellData -> cellData.getValue().getCodigo());
        nombreCol.setCellValueFactory(cellData -> cellData.getValue().getNombre());
        descripcionCol.setCellValueFactory(cellData -> cellData.getValue().getDescripcion());
        precioCol.setCellValueFactory(cellData -> new SimpleStringProperty(String.valueOf(cellData.getValue().getPrecio().getValue())));
        stockCol.setCellValueFactory(cellData -> new SimpleStringProperty(String.valueOf(cellData.getValue().getStock().getValue())));
        categoriaCol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getCategoria().toString()));
        tallaCol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getTalla().toString()));
        marcaCol.setCellValueFactory(cellData -> cellData.getValue().getMarca());
        colorCol.setCellValueFactory(cellData -> cellData.getValue().getColor());
        estadoCol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getEstado().toString()));

        agregarAccionBotones();
    }

    public void agregarAccionBotones() {
        opcionesCol = new TableColumn<>("Opciones");
        opcionesCol.setPrefWidth(200);

        Callback<TableColumn<Producto, Void>, TableCell<Producto, Void>> cellFactory = param -> new TableCell<>() {
            private final Button editarBtn = new Button("Editar");
            private final Button eliminarBtn = new Button("Eliminar");

            {
                editarBtn.setOnAction(event -> {
                    Producto p = getTableView().getItems().get(getIndex());
                    editarDatos(p, getIndex());
                });
                eliminarBtn.setOnAction(event -> {
                    eliminarProducto(getIndex());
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

    public void listarProductos() {
        listaProductos = FXCollections.observableArrayList(ps.findAll());
        tableView.setItems(listaProductos);
    }

    public void eliminarProducto(int index) {
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText("¿Está seguro de eliminar este producto?");
        confirmacion.setContentText("Esta acción no se puede deshacer");

        if (confirmacion.showAndWait().get() == ButtonType.OK) {
            ps.delete(index);
            listarProductos();
            mostrarAlerta("Éxito", "Producto eliminado correctamente", Alert.AlertType.INFORMATION);
        }
    }

    public void editarDatos(Producto p, int index) {
        txtCodigo.setText(p.getCodigo().getValue());
        txtNombre.setText(p.getNombre().getValue());
        txtDescripcion.setText(p.getDescripcion().getValue());
        txtPrecio.setText(String.valueOf(p.getPrecio().getValue()));
        txtStock.setText(String.valueOf(p.getStock().getValue()));
        cbxCategoria.setValue(p.getCategoria());
        cbxTalla.setValue(p.getTalla());
        txtMarca.setText(p.getMarca().getValue());
        txtColor.setText(p.getColor().getValue());
        cbxEstado.setValue(p.getEstado());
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