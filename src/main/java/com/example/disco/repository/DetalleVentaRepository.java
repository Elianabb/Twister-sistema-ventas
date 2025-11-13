package com.example.disco.repository;

import com.example.disco.model.DetalleVenta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface DetalleVentaRepository extends JpaRepository<DetalleVenta, Integer> {

    // Buscar todas las ventas de un producto dentro de un rango de fechas
    List<DetalleVenta> findByProductoIdAndFechaBetween(Integer productoId, LocalDate desde, LocalDate hasta);

    // Buscar todas las ventas (sin importar producto) dentro de un rango de fechas
    List<DetalleVenta> findByFechaBetween(LocalDate desde, LocalDate hasta);


}