package pe.edu.upeu.ventasropa.service;

import pe.edu.upeu.ventasropa.model.Cliente;

import java.util.List;

public interface ClienteServiceI {
    void save(Cliente cliente);
    List<Cliente> findAll();
    void update(Cliente cliente, int index);
    void delete(int index);
    Cliente findById(int index);
    Cliente buscarPorDni(String dni);
    List<Cliente> buscarPorNombre(String nombre);
}