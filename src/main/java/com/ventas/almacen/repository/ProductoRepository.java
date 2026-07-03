package com.ventas.almacen.repository;

import com.ventas.almacen.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository; // JpaRepository nos proporciona automáticamente: save(),findAll(), findById(), deleteById(), count()

public interface ProductoRepository
        extends JpaRepository<Producto, Long> {

}