package com.petbnb.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.petbnb.dto.ReservaCreateDTO;
import com.petbnb.service.ReservaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/reservas")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ReservaController {

    private final ReservaService reservaService;

    // c) Crear una reserva
    @PostMapping
    public ResponseEntity<?> crearReserva(@Valid @RequestBody ReservaCreateDTO dto) {
        Object respuesta = reservaService.crearReserva(dto);
        return ResponseEntity.ok(respuesta);
    }

    // e) Listar los servicios de una reserva
    @GetMapping("/{id}/servicios")
    public ResponseEntity<?> listarServiciosDeReserva(@PathVariable Long id) {
        return ResponseEntity.ok(reservaService.listarServiciosDeReserva(id));
    }
}
