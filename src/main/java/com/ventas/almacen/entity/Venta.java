package com.ventas.almacen.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;


@Entity //Indica que esta clase será una tabla en mysql


@Table(name = "ventas") //Nombre real de la tabla en la base de datos

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Venta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime fecha;

    private BigDecimal subtotal;

    private BigDecimal igv;

    private BigDecimal totalPagar;

    private String estado;

    @OneToMany(mappedBy = "venta", cascade = CascadeType.ALL) // CascadeType.ALL nos permite guardar los detalles junto con la venta
    private List<DetalleVenta> detalles;
}