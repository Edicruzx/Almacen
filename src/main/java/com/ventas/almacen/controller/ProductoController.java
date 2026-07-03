package com.ventas.almacen.controller;

import com.ventas.almacen.entity.Producto;
import com.ventas.almacen.service.ProductoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController //  Indica que esta clase recibirá peticiones http desde postman
@RequestMapping("/api/productos") // Ruta base para productos

@RequiredArgsConstructor
public class ProductoController {

    private final ProductoService productoService;


    @PostMapping    //Crea un producto nuevo
    public Producto guardar(@RequestBody Producto producto) {
        return productoService.guardar(producto);
    }


    @GetMapping  //Lista todos los productos
    public List<Producto> listar() {
        return productoService.listar();
    }


    @GetMapping("/{id}")  // Busca un producto por ID
    public Producto buscarPorId(@PathVariable Long id) {
        return productoService.buscarPorId(id);
    }


    @PutMapping("/{id}")  // Actualiza un producto
    public Producto actualizar(@PathVariable Long id, @RequestBody Producto producto) {
        return productoService.actualizar(id, producto);
    }


    @DeleteMapping("/{id}")  // Elimina un producto
    public String eliminar(@PathVariable Long id) {   // @PathVariable sirve para capturar el id que esta a su lado derecho
        productoService.eliminar(id);
        return "Producto eliminado correctamente";
    }
}