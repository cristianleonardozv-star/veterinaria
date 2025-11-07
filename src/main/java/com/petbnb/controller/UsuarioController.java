package com.petbnb.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.petbnb.service.MascotaService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/usuarios")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class UsuarioController {

    private final MascotaService mascotaService;

    // g) Listar las mascotas de un usuario
    @GetMapping("/{usuarioId}/mascotas")
    public ResponseEntity<?> listarMascotasPorUsuario(@PathVariable Long usuarioId) {
        return ResponseEntity.ok(mascotaService.listarPorUsuario(usuarioId));
    }
}
