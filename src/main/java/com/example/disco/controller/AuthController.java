package com.example.disco.controller;

import com.example.disco.dto.LoginRequest;
import com.example.disco.model.Empleado;
import com.example.disco.repository.EmpleadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:8080")
public class AuthController {

    @Autowired
    private EmpleadoRepository empleadoRepository;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        Optional<Empleado> empleadoOpt = empleadoRepository.findByCorreo(request.getCorreo());

        if (empleadoOpt.isPresent()) {
            Empleado empleado = empleadoOpt.get();
            if (empleado.getPassword().equals(request.getPassword())) {
                return ResponseEntity.ok(empleado);
            }
        }
        return ResponseEntity.status(401).body("❌ Credenciales inválidas");
    }
}