package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Usuario;
import com.example.demo.repository.UsuarioRepository;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository repo;

    // LISTAR TODOS
    public List<Usuario> listar() {
        return repo.findAll();
    }

    // GUARDAR
    public Usuario guardar(Usuario u) {
        return repo.save(u);
    }

    // BUSCAR POR ID
    public Usuario buscar(Long id) {
        return repo.findById(id).orElse(null);
    }

    // ACTUALIZAR
    public Usuario actualizar(Long id, Usuario nuevo) {

        Usuario u = repo.findById(id).orElse(null);

        if (u != null) {
            u.setNombre(nuevo.getNombre());
            u.setCorreo(nuevo.getCorreo());
            u.setPassword(nuevo.getPassword());
            u.setRol(nuevo.getRol());

            return repo.save(u);
        }

        return null;
    }

    // ELIMINAR
    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}