package pe.edu.upeu.ventasropa.service;

import pe.edu.upeu.ventasropa.model.Venta;

import java.util.List;

public interface VentaServiceI {
    void save(Venta venta);
    List<Venta> findAll();
    void update(Venta venta, int index);
    void delete(int index);
    Venta findById(int index);
    String generarNumeroVenta();
    List<Venta> buscarPorCliente(String dniCliente);
}