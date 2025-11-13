package com.example.disco.controller;

import com.example.disco.model.DetalleVenta;
import com.example.disco.model.Producto;
import com.example.disco.repository.DetalleVentaRepository;
import com.example.disco.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/detalleventa")
@CrossOrigin(origins = "*")
public class DetalleVentaController {


    @Autowired
    private DetalleVentaRepository detalleVentaRepository;

    @Autowired
    private ProductoRepository productoRepository;

    // Obtener todas las ventas
    @GetMapping
    public List<DetalleVenta> getAll() {
        return detalleVentaRepository.findAll();
    }

    // Guardar una nueva venta
    @PostMapping
    public ResponseEntity<?> save(@RequestBody DetalleVenta detalleVenta) {
        Producto producto = productoRepository.findById(detalleVenta.getProducto().getId())
                .orElse(null);

        if (producto == null) {
            return ResponseEntity.badRequest().body("Producto no encontrado");
        }

        if (producto.getCantidad() < detalleVenta.getCantidad()) {
            return ResponseEntity.badRequest()
                    .body("Stock insuficiente. Solo quedan " + producto.getCantidad() + " unidades de " + producto.getNombre());
        }

        // ⚡ Asignar precio unitario y total antes de guardar
        BigDecimal precioUnitario = BigDecimal.valueOf(producto.getPrecio());
        detalleVenta.setPreciounitario(precioUnitario);
        detalleVenta.setTotal(precioUnitario.multiply(BigDecimal.valueOf(detalleVenta.getCantidad())));

        // Descontar stock
        producto.setCantidad(producto.getCantidad() - detalleVenta.getCantidad());
        productoRepository.save(producto);

        // Guardar la venta
        detalleVentaRepository.save(detalleVenta);

        return ResponseEntity.ok("Venta registrada correctamente");
    }

    @GetMapping("/listar")
    public List<DetalleVenta> listarVentas() {
        return detalleVentaRepository.findAll();
    }


    // Reporte filtrado por producto y fechas
    @GetMapping("/reporte")
    public List<DetalleVenta> getReporte(
            @RequestParam(required = false) Integer productoId,
            @RequestParam(required = false) String desde,
            @RequestParam(required = false) String hasta) {

        LocalDate fechaDesde = (desde != null) ? LocalDate.parse(desde) : LocalDate.MIN;
        LocalDate fechaHasta = (hasta != null) ? LocalDate.parse(hasta) : LocalDate.now();

        if (productoId != null) {
            return detalleVentaRepository.findByProductoIdAndFechaBetween(productoId, fechaDesde, fechaHasta);
        } else {
            return detalleVentaRepository.findByFechaBetween(fechaDesde, fechaHasta);
        }
    }
}