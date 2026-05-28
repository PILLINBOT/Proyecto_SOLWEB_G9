package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Cliente;
import com.example.demo.service.ClienteService;

@RestController
@RequestMapping("/api/clients")
@CrossOrigin("*")
public class ClienteController {
	
    @Autowired
    private ClienteService service;

    // LISTAR
    @GetMapping
    public List<Cliente> listar() {
        return service.listar();
    }

    // GUARDAR
    @PostMapping
    public Cliente guardar(@RequestBody Cliente c) {
        return service.guardar(c);
    }

    // BUSCAR
    @GetMapping("/{id}")
    public Cliente buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    // ACTUALIZAR
    @PutMapping("/{id}")
    public Cliente actualizar(@PathVariable Long id,
                              @RequestBody Cliente c) {
        return service.actualizar(id, c);
    }

    // ELIMINAR
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}