package pe.edu.upeu.ventasropa.service;

import pe.edu.upeu.ventasropa.model.Producto;

import java.util.List;

public interface ProductoServiceI {
    void save(Producto producto);
    List<Producto> findAll();
    void update(Producto producto, int index);
    void delete(int index);
    Producto findById(int index);
    List<Producto> buscarPorNombre(String nombre);
    List<Producto> buscarPorCodigo(String codigo);
    void actualizarStock(String codigo, int cantidadVendida);
}