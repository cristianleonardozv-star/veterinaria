package com.petbnb.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.petbnb.service.MascotaService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/mascotas")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class MascotaController {

    private final MascotaService mascotaService;

    // b) Buscar una mascota por ID (incluye tipo)
    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Long id) {
        Object respuesta = mascotaService.buscarPorId(id);
        return ResponseEntity.ok(respuesta);
    }
}

