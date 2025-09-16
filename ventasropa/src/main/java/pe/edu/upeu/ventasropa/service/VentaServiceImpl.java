package pe.edu.upeu.ventasropa.service;

import org.springframework.stereotype.Service;
import pe.edu.upeu.ventasropa.model.Venta;
import pe.edu.upeu.ventasropa.repository.VentaRepository;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class VentaServiceImpl extends VentaRepository implements VentaServiceI {

    @Override
    public Venta findById(int index) {
        return listaVentas.get(index);
    }

    @Override
    public String generarNumeroVenta() {
        String fecha = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        int numeroConsecutivo = listaVentas.size() + 1;
        return "V" + fecha + String.format("%04d", numeroConsecutivo);
    }

    @Override
    public List<Venta> buscarPorCliente(String dniCliente) {
        return listaVentas.stream()
                .filter(v -> v.getCliente().getDni().getValue().equals(dniCliente))
                .collect(Collectors.toList());
    } public void save(Venta venta) {
        listaVentas.add(venta);
    }

    @Override
    public List<Venta> findAll() {
        if (listaVentas.isEmpty()) {
            return super.findAll();
        }
        return listaVentas;
    }

    @Override
    public void update(Venta venta, int index) {
        listaVentas.set(index, venta);
    }

    @Override
    public void delete(int index) {
        listaVentas.remove(index);
    }{

    }
}