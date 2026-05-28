package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Usuario;
import com.example.demo.service.UsuarioService;

@RestController
@RequestMapping("/api/users")
@CrossOrigin("*")
public class UsuarioController {

    @Autowired
    private UsuarioService service;

    // LISTAR TODOS
    @GetMapping
    public List<Usuario> listar() {
        return service.listar();
    }

    // GUARDAR NUEVO USUARIO
    @PostMapping
    public Usuario guardar(@RequestBody Usuario u) {
        return service.guardar(u);
    }

    // BUSCAR POR ID
    @GetMapping("/{id}")
    public Usuario buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    // ACTUALIZAR USUARIO
    @PutMapping("/{id}")
    public Usuario actualizar(@PathVariable Long id,
                              @RequestBody Usuario u) {
        return service.actualizar(id, u);
    }

    // ELIMINAR USUARIO
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}