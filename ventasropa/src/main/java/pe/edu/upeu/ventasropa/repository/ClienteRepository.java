package pe.edu.upeu.ventasropa.repository;

import pe.edu.upeu.ventasropa.enums.Estado;
import pe.edu.upeu.ventasropa.model.Cliente;

import java.util.ArrayList;
import java.util.List;

public abstract class ClienteRepository {
    public List<Cliente> listaClientes = new ArrayList<>();

    public List<Cliente> findAll() {
        listaClientes.add(new Cliente("12345678", "María", "González López", "987654321",
                "maria.gonzalez@email.com", "Av. Lima 123", Estado.ACTIVO));

        listaClientes.add(new Cliente("87654321", "Carlos", "Rodríguez Pérez", "976543210",
                "carlos.rodriguez@email.com", "Jr. Cusco 456", Estado.ACTIVO));

        listaClientes.add(new Cliente("11223344", "Ana", "Torres Silva", "965432109",
                "ana.torres@email.com", "Calle Arequipa 789", Estado.ACTIVO));

        listaClientes.add(new Cliente("44332211", "José", "Mendoza Castro", "954321098",
                "jose.mendoza@email.com", "Av. Tacna 321", Estado.ACTIVO));

        return listaClientes;
    }
}