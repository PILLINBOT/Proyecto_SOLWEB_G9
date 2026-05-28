package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Cliente;
import com.example.demo.repository.ClienteRepository;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository repo;

    // LISTAR
    public List<Cliente> listar() {
        return repo.findAll();
    }

    // GUARDAR
    public Cliente guardar(Cliente c) {
        return repo.save(c);
    }

    // BUSCAR
    public Cliente buscar(Long id) {
        return repo.findById(id).orElse(null);
    }

    // ACTUALIZAR
    public Cliente actualizar(Long id, Cliente nuevo) {

        Cliente c = repo.findById(id).orElse(null);

        if (c != null) {

            c.setNombre(nuevo.getNombre());
            c.setTelefono(nuevo.getTelefono());
            c.setDireccion(nuevo.getDireccion());
            c.setCorreo(nuevo.getCorreo());
            c.setTipoCliente(nuevo.getTipoCliente());

            return repo.save(c);
        }

        return null;
    }

    // ELIMINAR
    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}