package pe.edu.upeu.ventasropa.service;

import org.springframework.stereotype.Service;
import pe.edu.upeu.ventasropa.model.Producto;
import pe.edu.upeu.ventasropa.repository.ProductoRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductoServiceImpl extends ProductoRepository implements ProductoServiceI {

    @Override
    public void save(Producto producto) {
        listaProductos.add(producto);
    }

    @Override
    public List<Producto> findAll() {
        if (listaProductos.isEmpty()) {
            return super.findAll();
        }
        return listaProductos;
    }

    @Override
    public void update(Producto producto, int index) {
        listaProductos.set(index, producto);
    }

    @Override
    public void delete(int index) {
        listaProductos.remove(index);
    }

    @Override
    public Producto findById(int index) {
        return listaProductos.get(index);
    }

    @Override
    public List<Producto> buscarPorNombre(String nombre) {
        return listaProductos.stream()
                .filter(p -> p.getNombre().getValue().toLowerCase().contains(nombre.toLowerCase()))
                .collect(Collectors.toList());
    }

    @Override
    public List<Producto> buscarPorCodigo(String codigo) {
        return listaProductos.stream()
                .filter(p -> p.getCodigo().getValue().equals(codigo))
                .collect(Collectors.toList());
    }

    @Override
    public void actualizarStock(String codigo, int cantidadVendida) {
        for (Producto producto : listaProductos) {
            if (producto.getCodigo().getValue().equals(codigo)) {
                int stockActual = producto.getStock().getValue();
                producto.getStock().setValue(stockActual - cantidadVendida);
                break;
            }
        }
    }
}