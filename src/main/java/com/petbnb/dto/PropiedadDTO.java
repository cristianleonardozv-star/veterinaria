package com.petbnb.dto;

import lombok.Data;

@Data
public class PropiedadDTO {
    private Long id;
    private String nombre;
    private String descripcion;
    private String direccion;
    private Integer capacidad;
    private Double precioPorNoche;
    private Long cuidadorId;
    private String cuidadorNombre;
}
