package com.petbnb.dto;

import java.time.LocalDate;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ReservaCreateDTO {

    @NotNull(message = "El campo propiedadId es obligatorio")
    private Long propiedadId;

    @NotNull(message = "El campo mascotaId es obligatorio")
    private Long mascotaId;

    @NotNull(message = "El campo fechaInicio es obligatorio")
    private LocalDate fechaInicio;

    @NotNull(message = "El campo fechaFin es obligatorio")
    private LocalDate fechaFin;
}
