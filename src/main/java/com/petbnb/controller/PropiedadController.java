package com.petbnb.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.petbnb.dto.PropiedadDTO;
import com.petbnb.service.PropiedadService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/propiedades")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class PropiedadController {

    private final PropiedadService propiedadService;

    // a) Listar todas las propiedades
    @GetMapping
    public ResponseEntity<?> listarPropiedades() {
        return ResponseEntity.ok(propiedadService.listar());
    }

    // d) Actualizar una propiedad
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarPropiedad(@PathVariable Long id, @RequestBody PropiedadDTO dto) {
        Object respuesta = propiedadService.actualizar(id, dto);
        return ResponseEntity.ok(respuesta);
    }

    // f) Agregar un servicio a una propiedad
    @PostMapping("/{id}/servicios")
    public ResponseEntity<?> agregarServicio(@PathVariable Long id, @RequestParam Long servicioId) {
        Object respuesta = propiedadService.agregarServicio(id, servicioId);
        return ResponseEntity.ok(respuesta);
    }

    // h) Desasociar un servicio de una propiedad
    @DeleteMapping("/{id}/servicios/{servicioId}")
    public ResponseEntity<?> eliminarServicio(@PathVariable Long id, @PathVariable Long servicioId) {
        Object respuesta = propiedadService.desasociarServicio(id, servicioId);
        return ResponseEntity.ok(respuesta);
    }
}
