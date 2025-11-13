package com.example.disco.repository;

import com.example.disco.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Integer> {

    Producto findByNombre(String nombre);
}
