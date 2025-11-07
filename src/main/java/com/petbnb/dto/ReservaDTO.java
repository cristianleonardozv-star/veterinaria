package com.petbnb.dto;

import java.time.LocalDate;
import lombok.Data;

@Data
public class ReservaDTO {
    private Long id;
    private String estado;
    private Long propiedadId;
    private String propiedadNombre;
    private Long mascotaId;
    private String mascotaNombre;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
}
