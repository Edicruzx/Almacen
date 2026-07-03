package com.ventas.almacen.service;

import com.ventas.almacen.entity.Producto;
import com.ventas.almacen.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service //  Indica que esta clase tendrá la lógica del negocio


@RequiredArgsConstructor // Crea automaticamente el constructor para inyectar productorepository
public class ProductoService {

    private final ProductoRepository productoRepository;

    public Producto guardar(Producto producto) {
        return productoRepository.save(producto);
    }

    public List<Producto> listar() {
        return productoRepository.findAll();
    }

    public Producto buscarPorId(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con ID: " + id));
    }

    public Producto actualizar(Long id, Producto producto) {
        Producto productoExistente = buscarPorId(id);

        productoExistente.setNombre(producto.getNombre());
        productoExistente.setDescripcion(producto.getDescripcion());
        productoExistente.setPrecioCompra(producto.getPrecioCompra());
        productoExistente.setPrecioVenta(producto.getPrecioVenta());
        productoExistente.setStockActual(producto.getStockActual());
        productoExistente.setStockMinimo(producto.getStockMinimo());

        return productoRepository.save(productoExistente);
    }

    public void eliminar(Long id) {
        Producto producto = buscarPorId(id);
        productoRepository.delete(producto);
    }
}