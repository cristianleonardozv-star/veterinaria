package com.petbnb.service;

import java.util.*;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import com.petbnb.dto.ReservaCreateDTO;
import com.petbnb.dto.ReservaDTO;
import com.petbnb.dto.ServicioDTO;
import com.petbnb.entity.Reserva;
import com.petbnb.repository.MascotaRepository;
import com.petbnb.repository.PropiedadRepository;
import com.petbnb.repository.ReservaRepository;
import com.petbnb.repository.ServiciosReservasRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ReservaService {

    private final ReservaRepository reservaRepo;
    private final PropiedadRepository propiedadRepo;
    private final MascotaRepository mascotaRepo;
    private final ServiciosReservasRepository srRepo;

    // c) Crear una reserva
    public Object crearReserva(ReservaCreateDTO dto) {
        var prop = propiedadRepo.findById(dto.getPropiedadId()).orElse(null);
        if (prop == null)
            return error("Propiedad no encontrada");

        var mas = mascotaRepo.findById(dto.getMascotaId()).orElse(null);
        if (mas == null)
            return error("Mascota no encontrada");

        Reserva r = new Reserva();
        r.setPropiedad(prop);
        r.setMascota(mas);
        r.setFechaInicio(dto.getFechaInicio());
        r.setFechaFin(dto.getFechaFin());
        r.setEstado("PENDIENTE");

        Reserva guardada = reservaRepo.save(r);
        return toDTO(guardada);
    }

    // e) Listar los servicios de una reserva
    public List<ServicioDTO> listarServiciosDeReserva(Long reservaId) {
        return srRepo.findByReserva_Id(reservaId).stream().map(link -> {
            var s = link.getServicio();
            ServicioDTO dto = new ServicioDTO();
            dto.setId(s.getId());
            dto.setNombre(s.getNombre());
            dto.setDescripcion(s.getDescripcion());
            return dto;
        }).collect(Collectors.toList());
    }

    private ReservaDTO toDTO(Reserva r) {
        ReservaDTO dto = new ReservaDTO();
        dto.setId(r.getId());
        dto.setEstado(r.getEstado());
        dto.setPropiedadId(r.getPropiedad().getId());
        dto.setPropiedadNombre(r.getPropiedad().getNombre());
        dto.setMascotaId(r.getMascota().getId());
        dto.setMascotaNombre(r.getMascota().getNombre());
        dto.setFechaInicio(r.getFechaInicio());
        dto.setFechaFin(r.getFechaFin());
        return dto;
    }

    private Map<String, Object> error(String msg) {
        return Map.of("error", true, "msg", msg);
    }
}
