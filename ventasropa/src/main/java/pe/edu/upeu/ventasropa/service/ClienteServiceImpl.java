package pe.edu.upeu.ventasropa.service;

import org.springframework.stereotype.Service;
import pe.edu.upeu.ventasropa.model.Cliente;
import pe.edu.upeu.ventasropa.repository.ClienteRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClienteServiceImpl extends ClienteRepository implements ClienteServiceI {

    @Override
    public void save(Cliente cliente) {
        listaClientes.add(cliente);
    }

    @Override
    public List<Cliente> findAll() {
        if (listaClientes.isEmpty()) {
            return super.findAll();
        }
        return listaClientes;
    }

    @Override
    public void update(Cliente cliente, int index) {
        listaClientes.set(index, cliente);
    }

    @Override
    public void delete(int index) {
        listaClientes.remove(index);
    }

    @Override
    public Cliente findById(int index) {
        return listaClientes.get(index);
    }

    @Override
    public Cliente buscarPorDni(String dni) {
        return listaClientes.stream()
                .filter(c -> c.getDni().getValue().equals(dni))
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Cliente> buscarPorNombre(String nombre) {
        return listaClientes.stream()
                .filter(c -> c.getNombres().getValue().toLowerCase().contains(nombre.toLowerCase()) ||
                        c.getApellidos().getValue().toLowerCase().contains(nombre.toLowerCase()))
                .collect(Collectors.toList());
    }
}