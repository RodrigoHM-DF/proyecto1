package pe.edu.upeu.ventasropa.repository;

import pe.edu.upeu.ventasropa.enums.Categoria;
import pe.edu.upeu.ventasropa.enums.Estado;
import pe.edu.upeu.ventasropa.enums.Talla;
import pe.edu.upeu.ventasropa.model.Producto;

import java.util.ArrayList;
import java.util.List;

public abstract class ProductoRepository {
    public List<Producto> listaProductos = new ArrayList<>();

    public List<Producto> findAll() {
        listaProductos.add(new Producto("P001", "Camisa Formal Blanca", "Camisa formal de algodón",
                89.90, 25, Categoria.CAMISAS, Talla.M, "Hugo Boss", "Blanco", Estado.ACTIVO));

        listaProductos.add(new Producto("P002", "Pantalón Jean Azul", "Pantalón jean clásico",
                129.90, 15, Categoria.PANTALONES, Talla.L, "Levi's", "Azul", Estado.ACTIVO));

        listaProductos.add(new Producto("P003", "Vestido Casual Negro", "Vestido casual de verano",
                159.90, 8, Categoria.VESTIDOS, Talla.S, "Zara", "Negro", Estado.ACTIVO));

        listaProductos.add(new Producto("P004", "Zapatos Deportivos", "Zapatillas para correr",
                299.90, 12, Categoria.ZAPATOS, Talla.XL, "Nike", "Blanco/Negro", Estado.ACTIVO));

        listaProductos.add(new Producto("P005", "Camisa Polo Roja", "Polo casual de algodón",
                69.90, 30, Categoria.CAMISAS, Talla.M, "Lacoste", "Rojo", Estado.ACTIVO));

        return listaProductos;
    }
}