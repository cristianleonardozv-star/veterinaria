package com.petbnb.dto;

import lombok.Data;

@Data
public class MascotaDTO {
    private Long id;
    private String nombre;
    private Long clienteId;
    private String clienteNombre;
    private Long tipoId;
    private String tipoNombre;
}
