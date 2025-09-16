package pe.edu.upeu.ventasropa.model;

import javafx.beans.property.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class DetalleVenta {
    private Producto producto;
    private IntegerProperty cantidad;
    private DoubleProperty precioUnitario;
    private DoubleProperty subtotal;

    public DetalleVenta(Producto producto, int cantidad, double precioUnitario) {
        this.producto = producto;
        this.cantidad = new SimpleIntegerProperty(cantidad);
        this.precioUnitario = new SimpleDoubleProperty(precioUnitario);
        this.subtotal = new SimpleDoubleProperty(cantidad * precioUnitario);
    }

    public void calcularSubtotal() {
        subtotal.setValue(cantidad.getValue() * precioUnitario.getValue());
    }
}