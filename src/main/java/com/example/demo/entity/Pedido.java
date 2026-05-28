package com.example.demo.entity;

import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "pedidos")
@Data
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // CLIENTE
    private String cliente;

    // PRODUCTO
    private String producto;

    // CANTIDAD
    private Integer cantidad;

    // TOTAL
    private Double total;

    // FECHA
    private LocalDate fecha;
}