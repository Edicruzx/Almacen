package com.ventas.almacen.dto;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class DetalleVentaRequest {

    private Long productoId;

    private Integer cantidad;
}