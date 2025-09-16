package pe.edu.upeu.ventasropa.model;

import javafx.beans.property.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import pe.edu.upeu.ventasropa.enums.Estado;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Venta {
    private StringProperty numeroVenta;
    private Cliente cliente;
    private LocalDateTime fechaVenta;
    private DoubleProperty subtotal;
    private DoubleProperty igv;
    private DoubleProperty total;
    private Estado estado;
    private List<DetalleVenta> detalles;

    public Venta(String numeroVenta, Cliente cliente, double subtotal, double igv, double total, Estado estado) {
        this.numeroVenta = new SimpleStringProperty(numeroVenta);
        this.cliente = cliente;
        this.fechaVenta = LocalDateTime.now();
        this.subtotal = new SimpleDoubleProperty(subtotal);
        this.igv = new SimpleDoubleProperty(igv);
        this.total = new SimpleDoubleProperty(total);
        this.estado = estado;
        this.detalles = new ArrayList<>();
    }

    public void calcularTotales() {
        double sub = detalles.stream().mapToDouble(d -> d.getSubtotal().getValue()).sum();
        double igvCalc = sub * 0.18;
        double totalCalc = sub + igvCalc;

        this.subtotal.setValue(sub);
        this.igv.setValue(igvCalc);
        this.total.setValue(totalCalc);
    }
}