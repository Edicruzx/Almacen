package com.ventas.almacen.entity;

// jpa
import jakarta.persistence.Entity;          //Marca la clase como entidad de base de datos
import jakarta.persistence.Table;           //Permite definir el nombre de la tabla
import jakarta.persistence.Id;              //Marca el atributo como llave primaria
import jakarta.persistence.GeneratedValue;  //Genera el ID automaticamente
import jakarta.persistence.GenerationType;  //Estrategia de generación del id


import lombok.*;


import java.math.BigDecimal;

@Entity //Indica que esta clase será una tabla en mysql

@Table(name = "productos") // Permite especificar el nombre de la tabla


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Producto {

    @Id // Define la llave primaria

    @GeneratedValue(strategy = GenerationType.IDENTITY) // Hace que mysql genere el id automáticamente 1,2,3,4..
    private Long id;

    private String nombre;
    private String descripcion;
    private BigDecimal precioCompra; //Se usa para evitar errores de precision
    private BigDecimal precioVenta;
    private Integer stockActual;
    private Integer stockMinimo;
}