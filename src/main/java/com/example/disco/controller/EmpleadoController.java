package com.example.disco.controller;

import com.example.disco.model.Empleado;
import com.example.disco.repository.EmpleadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/empleados")
@CrossOrigin(origins = "http://localhost:8080")
public class EmpleadoController {

    @Autowired
    private EmpleadoRepository empleadoRepository;

    @PostMapping("/registrar")
    public ResponseEntity<Empleado> registrarEmpleado(@RequestBody Empleado empleado) {
        return ResponseEntity.ok(empleadoRepository.save(empleado));
    }

    @GetMapping
    public ResponseEntity<List<Empleado>> listarEmpleados() {
        return ResponseEntity.ok(empleadoRepository.findAll());
    }

    @PutMapping("/actualizar/{correo}")
    public ResponseEntity<Empleado> actualizarPerfil(@PathVariable String correo, @RequestBody Empleado nuevosDatos) {
        return empleadoRepository.findByCorreo(correo)
                .map(empleado -> {
                    empleado.setNombres(nuevosDatos.getNombres());
                    empleado.setCorreo(nuevosDatos.getCorreo());
                    empleado.setTelefono(nuevosDatos.getTelefono());
                    empleado.setDireccion(nuevosDatos.getDireccion());
                    return ResponseEntity.ok(empleadoRepository.save(empleado));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/perfil/{correo}")
    public ResponseEntity<?> obtenerPerfil(@PathVariable String correo) {
        Optional<Empleado> empleadoOpt = empleadoRepository.findByCorreo(correo);

        if (empleadoOpt.isPresent()) {
            return ResponseEntity.ok(empleadoOpt.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

}