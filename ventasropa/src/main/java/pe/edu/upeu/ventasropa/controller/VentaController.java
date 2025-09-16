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
import pe.edu.upeu.ventasropa.model.DetalleVenta;
import pe.edu.upeu.ventasropa.model.Producto;
import pe.edu.upeu.ventasropa.model.Venta;
import pe.edu.upeu.ventasropa.service.ClienteServiceI;
import pe.edu.upeu.ventasropa.service.ProductoServiceI;
import pe.edu.upeu.ventasropa.service.VentaServiceI;

import java.text.DecimalFormat;

@Controller
public class VentaController {

    @FXML private TextField txtDniCliente, txtNombreCliente, txtCodigoProducto, txtNombreProducto, txtPrecioProducto, txtCantidad;
    @FXML private Label lblNumeroVenta, lblSubtotal, lblIgv, lblTotal;
    @FXML private Button btnBuscarCliente, btnBuscarProducto, btnAgregarProducto, btnEliminarItem, btnProcesarVenta, btnNuevaVenta;
    @FXML private TableView<DetalleVenta> tableDetalle;
    @FXML private TableColumn<DetalleVenta, String> colProducto, colCantidad, colPrecio, colSubtotal;
    private TableColumn<DetalleVenta, Void> colOpciones;

    private ObservableList<DetalleVenta> listaDetalles;
    private Cliente clienteSeleccionado;
    private Producto productoSeleccionado;
    private DecimalFormat df = new DecimalFormat("#.##");

    @Autowired private ClienteServiceI cs;
    @Autowired private ProductoServiceI ps;
    @Autowired private VentaServiceI vs;

    @FXML
    public void initialize() {
        listaDetalles = FXCollections.observableArrayList();
        definirColumnas();
        nuevaVenta();
    }

    @FXML
    public void buscarCliente() {
        String dni = txtDniCliente.getText().trim();
        if (!dni.isEmpty()) {
            clienteSeleccionado = cs.buscarPorDni(dni);
            if (clienteSeleccionado != null) {
                txtNombreCliente.setText(clienteSeleccionado.getNombreCompleto());
            } else {
                txtNombreCliente.setText("");
                mostrarAlerta("No encontrado", "Cliente no encontrado", Alert.AlertType.WARNING);
            }
        }
    }

    @FXML
    public void buscarProducto() {
        String codigo = txtCodigoProducto.getText().trim();
        if (!codigo.isEmpty()) {
            var productos = ps.buscarPorCodigo(codigo);
            if (!productos.isEmpty()) {
                productoSeleccionado = productos.get(0);
                txtNombreProducto.setText(productoSeleccionado.getNombre().getValue());
                txtPrecioProducto.setText(String.valueOf(productoSeleccionado.getPrecio().getValue()));
            } else {
                txtNombreProducto.setText("");
                txtPrecioProducto.setText("");
                mostrarAlerta("No encontrado", "Producto no encontrado", Alert.AlertType.WARNING);
            }
        }
    }

    @FXML
    public void agregarProducto() {
        if (validarProducto()) {
            try {
                int cantidad = Integer.parseInt(txtCantidad.getText());
                double precio = Double.parseDouble(txtPrecioProducto.getText());

                // Verificar stock disponible
                if (cantidad > productoSeleccionado.getStock().getValue()) {
                    mostrarAlerta("Stock insuficiente", "Stock disponible: " + productoSeleccionado.getStock().getValue(), Alert.AlertType.WARNING);
                    return;
                }

                // Verificar si el producto ya existe en la lista
                DetalleVenta detalleExistente = listaDetalles.stream()
                        .filter(d -> d.getProducto().getCodigo().getValue().equals(productoSeleccionado.getCodigo().getValue()))
                        .findFirst()
                        .orElse(null);

                if (detalleExistente != null) {
                    // Actualizar cantidad existente
                    int nuevaCantidad = detalleExistente.getCantidad().getValue() + cantidad;
                    if (nuevaCantidad > productoSeleccionado.getStock().getValue()) {
                        mostrarAlerta("Stock insuficiente", "Stock disponible: " + productoSeleccionado.getStock().getValue(), Alert.AlertType.WARNING);
                        return;
                    }
                    detalleExistente.getCantidad().setValue(nuevaCantidad);
                    detalleExistente.calcularSubtotal();
                } else {
                    // Crear nuevo detalle
                    DetalleVenta detalle = new DetalleVenta(productoSeleccionado, cantidad, precio);
                    listaDetalles.add(detalle);
                }

                limpiarProducto();
                calcularTotales();
                tableDetalle.refresh();

            } catch (NumberFormatException e) {
                mostrarAlerta("Error", "Ingrese valores numéricos válidos", Alert.AlertType.ERROR);
            }
        }
    }

    @FXML
    public void procesarVenta() {
        if (validarVenta()) {
            try {
                Venta venta = new Venta();
                venta.setNumeroVenta(new SimpleStringProperty(lblNumeroVenta.getText()));
                venta.setCliente(clienteSeleccionado);
                venta.setSubtotal(new javafx.beans.property.SimpleDoubleProperty(Double.parseDouble(lblSubtotal.getText())));
                venta.setIgv(new javafx.beans.property.SimpleDoubleProperty(Double.parseDouble(lblIgv.getText())));
                venta.setTotal(new javafx.beans.property.SimpleDoubleProperty(Double.parseDouble(lblTotal.getText())));
                venta.setEstado(Estado.COMPLETADO);
                venta.setDetalles(listaDetalles.stream().toList());

                // Actualizar stock de productos
                for (DetalleVenta detalle : listaDetalles) {
                    ps.actualizarStock(detalle.getProducto().getCodigo().getValue(),
                            detalle.getCantidad().getValue());
                }

                vs.save(venta);

                mostrarAlerta("Éxito", "Venta procesada correctamente\nNúmero de venta: " + venta.getNumeroVenta().getValue(), Alert.AlertType.INFORMATION);
                nuevaVenta();

            } catch (NumberFormatException e) {
                mostrarAlerta("Error", "Error al procesar la venta", Alert.AlertType.ERROR);
            }
        }
    }

    @FXML
    public void nuevaVenta() {
        lblNumeroVenta.setText(vs.generarNumeroVenta());
        txtDniCliente.setText("");
        txtNombreCliente.setText("");
        clienteSeleccionado = null;
        limpiarProducto();
        listaDetalles.clear();
        calcularTotales();
    }

    private void limpiarProducto() {
        txtCodigoProducto.setText("");
        txtNombreProducto.setText("");
        txtPrecioProducto.setText("");
        txtCantidad.setText("1");
        productoSeleccionado = null;
    }

    private boolean validarProducto() {
        if (productoSeleccionado == null) {
            mostrarAlerta("Error", "Debe seleccionar un producto", Alert.AlertType.ERROR);
            return false;
        }
        if (txtCantidad.getText().trim().isEmpty()) {
            mostrarAlerta("Error", "Debe ingresar la cantidad", Alert.AlertType.ERROR);
            return false;
        }
        return true;
    }

    private boolean validarVenta() {
        if (clienteSeleccionado == null) {
            mostrarAlerta("Error", "Debe seleccionar un cliente", Alert.AlertType.ERROR);
            return false;
        }
        if (listaDetalles.isEmpty()) {
            mostrarAlerta("Error", "Debe agregar al menos un producto", Alert.AlertType.ERROR);
            return false;
        }
        return true;
    }

    private void calcularTotales() {
        double subtotal = listaDetalles.stream()
                .mapToDouble(d -> d.getSubtotal().getValue())
                .sum();
        double igv = subtotal * 0.18;
        double total = subtotal + igv;

        lblSubtotal.setText(df.format(subtotal));
        lblIgv.setText(df.format(igv));
        lblTotal.setText(df.format(total));
    }

    public void definirColumnas() {
        colProducto.setCellValueFactory(cellData ->
                cellData.getValue().getProducto().getNombre());
        colCantidad.setCellValueFactory(cellData ->
                new SimpleStringProperty(String.valueOf(cellData.getValue().getCantidad().getValue())));
        colPrecio.setCellValueFactory(cellData ->
                new SimpleStringProperty(df.format(cellData.getValue().getPrecioUnitario().getValue())));
        colSubtotal.setCellValueFactory(cellData ->
                new SimpleStringProperty(df.format(cellData.getValue().getSubtotal().getValue())));

        agregarAccionBotones();
        tableDetalle.setItems(listaDetalles);
    }

    public void agregarAccionBotones() {
        colOpciones = new TableColumn<>("Opciones");
        colOpciones.setPrefWidth(100);

        Callback<TableColumn<DetalleVenta, Void>, TableCell<DetalleVenta, Void>> cellFactory = param -> new TableCell<>() {
            private final Button eliminarBtn = new Button("Eliminar");

            {
                eliminarBtn.setOnAction(event -> {
                    DetalleVenta detalle = getTableView().getItems().get(getIndex());
                    eliminarDetalle(detalle);
                });
            }

            @Override
            public void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    setGraphic(eliminarBtn);
                }
            }
        };

        colOpciones.setCellFactory(cellFactory);
        tableDetalle.getColumns().add(colOpciones);
    }

    private void eliminarDetalle(DetalleVenta detalle) {
        listaDetalles.remove(detalle);
        calcularTotales();
        tableDetalle.refresh();
    }

    private void mostrarAlerta(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }{
    }
}