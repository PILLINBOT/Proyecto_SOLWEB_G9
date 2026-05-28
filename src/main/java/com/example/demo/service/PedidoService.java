package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Pedido;
import com.example.demo.repository.PedidoRepository;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository repo;

    // LISTAR
    public List<Pedido> listar() {
        return repo.findAll();
    }

    // GUARDAR
    public Pedido guardar(Pedido p) {
        return repo.save(p);
    }

    // BUSCAR
    public Pedido buscar(Long id) {
        return repo.findById(id).orElse(null);
    }

    // ACTUALIZAR
    public Pedido actualizar(Long id, Pedido nuevo) {

        Pedido p = repo.findById(id).orElse(null);

        if (p != null) {

            p.setCliente(nuevo.getCliente());
            p.setProducto(nuevo.getProducto());
            p.setCantidad(nuevo.getCantidad());
            p.setTotal(nuevo.getTotal());
            p.setFecha(nuevo.getFecha());

            return repo.save(p);
        }

        return null;
    }

    // ELIMINAR
    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}