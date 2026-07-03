package com.ventas.almacen.controller;

import com.ventas.almacen.dto.VentaRequest;
import com.ventas.almacen.entity.Venta;
import com.ventas.almacen.service.VentaService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController //Recibe peticiones http desde Postman

@RequestMapping("/api/ventas") // Ruta principal para ventas

@RequiredArgsConstructor
public class VentaController {

    private final VentaService ventaService;

    @PostMapping
    public Venta registrarVenta(@RequestBody VentaRequest request) {
        return ventaService.registrarVenta(request);
    }

    @GetMapping
    public List<Venta> listarVentas() {
        return ventaService.listarVentas();
    }

    @GetMapping("/{id}")
    public Venta buscarPorId(@PathVariable Long id) {
        return ventaService.buscarPorId(id);
    }
}