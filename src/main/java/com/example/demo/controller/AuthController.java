package com.example.demo.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.LoginRequest;
import com.example.demo.entity.Usuario;
import com.example.demo.repository.UsuarioRepository;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired
    private UsuarioRepository repo;

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {

        Optional<Usuario> usuario = repo.findByCorreo(request.getCorreo());

        if (usuario.isPresent()) {

            if (usuario.get().getPassword().equals(request.getPassword())) {
                return "Login correcto";
            }
        }

        return "Correo o contraseña incorrectos";
    }
}