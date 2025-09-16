package pe.edu.upeu.ventasropa.repository;

import pe.edu.upeu.ventasropa.enums.Estado;
import pe.edu.upeu.ventasropa.model.Cliente;
import pe.edu.upeu.ventasropa.model.Venta;

import java.util.ArrayList;
import java.util.List;

public abstract class VentaRepository {
    public List<Venta> listaVentas = new ArrayList<>();

    public List<Venta> findAll() {
        // Se pueden agregar ventas de ejemplo aquí si es necesario
        return listaVentas;
    }
}