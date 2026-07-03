package com.ventas.almacen.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

/*
 Representa cada producto vendido dentro de una venta.
*/
@Entity
@Table(name = "detalle_ventas")

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DetalleVenta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "venta_id")  // Muchos detalles pertenecen a una venta
    private Venta venta;

    @ManyToOne
    @JoinColumn(name = "producto_id")  // Muchos detalles pueden tener el mismo producto
    private Producto producto;

    private Integer cantidad;

    private BigDecimal precioUnitario;

    private BigDecimal subtotal;
}