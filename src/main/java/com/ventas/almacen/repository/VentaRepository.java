package com.ventas.almacen.repository;

import com.ventas.almacen.entity.Venta;
import org.springframework.data.jpa.repository.JpaRepository; // JpaRepository nos da métodos listos: save(), findAll() ,findById(),  delete()

public interface VentaRepository extends JpaRepository<Venta, Long> {
}