package pe.edu.upeu.ventasropa.model;

import javafx.beans.property.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import pe.edu.upeu.ventasropa.enums.Categoria;
import pe.edu.upeu.ventasropa.enums.Estado;
import pe.edu.upeu.ventasropa.enums.Talla;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Producto {
    private StringProperty codigo;
    private StringProperty nombre;
    private StringProperty descripcion;
    private DoubleProperty precio;
    private IntegerProperty stock;
    private Categoria categoria;
    private Talla talla;
    private StringProperty marca;
    private StringProperty color;
    private Estado estado;

    public Producto(String codigo, String nombre, String descripcion, double precio,
                    int stock, Categoria categoria, Talla talla, String marca, String color, Estado estado) {
        this.codigo = new SimpleStringProperty(codigo);
        this.nombre = new SimpleStringProperty(nombre);
        this.descripcion = new SimpleStringProperty(descripcion);
        this.precio = new SimpleDoubleProperty(precio);
        this.stock = new SimpleIntegerProperty(stock);
        this.categoria = categoria;
        this.talla = talla;
        this.marca = new SimpleStringProperty(marca);
        this.color = new SimpleStringProperty(color);
        this.estado = estado;
    }
}