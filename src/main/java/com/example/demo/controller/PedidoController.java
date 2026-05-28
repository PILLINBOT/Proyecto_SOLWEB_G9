package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Pedido;
import com.example.demo.service.PedidoService;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin("*")
public class PedidoController {

    @Autowired
    private PedidoService service;

    // LISTAR
    @GetMapping
    public List<Pedido> listar() {
        return service.listar();
    }

    // GUARDAR
    @PostMapping
    public Pedido guardar(@RequestBody Pedido p) {
        return service.guardar(p);
    }

    // BUSCAR
    @GetMapping("/{id}")
    public Pedido buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    // ACTUALIZAR
    @PutMapping("/{id}")
    public Pedido actualizar(@PathVariable Long id,
                             @RequestBody Pedido p) {
        return service.actualizar(id, p);
    }

    // ELIMINAR
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}