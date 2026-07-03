package com.ventas.almacen.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class VentaRequest {

    private List<DetalleVentaRequest> detalles;
}