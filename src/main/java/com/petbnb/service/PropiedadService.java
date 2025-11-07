package com.petbnb.service;

import java.util.*;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import com.petbnb.dto.PropiedadDTO;
import com.petbnb.dto.ServicioDTO;
import com.petbnb.entity.Propiedad;
import com.petbnb.entity.Servicio;
import com.petbnb.entity.ServiciosPropiedades;
import com.petbnb.entity.ServiciosPropiedadesId;
import com.petbnb.repository.PropiedadRepository;
import com.petbnb.repository.ServicioRepository;
import com.petbnb.repository.ServiciosPropiedadesRepository;
import com.petbnb.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PropiedadService {

    private final PropiedadRepository propiedadRepo;
    private final UsuarioRepository usuarioRepo;
    private final ServicioRepository servicioRepo;
    private final ServiciosPropiedadesRepository spRepo;

    // a) Listar todas las propiedades
    public List<PropiedadDTO> listar() {
        return propiedadRepo.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // d) Actualizar una propiedad
    public Object actualizar(Long id, PropiedadDTO dto) {
        var p = propiedadRepo.findById(id).orElse(null);
        if (p == null)
            return error("Propiedad no encontrada");

        if (dto.getNombre() != null) p.setNombre(dto.getNombre());
        if (dto.getDescripcion() != null) p.setDescripcion(dto.getDescripcion());
        if (dto.getDireccion() != null) p.setDireccion(dto.getDireccion());
        if (dto.getCapacidad() != null) p.setCapacidad(dto.getCapacidad());
        if (dto.getPrecioPorNoche() != null) p.setPrecioPorNoche(dto.getPrecioPorNoche());

        if (dto.getCuidadorId() != null) {
            var cuidador = usuarioRepo.findById(dto.getCuidadorId()).orElse(null);
            if (cuidador == null)
                return error("Cuidador no encontrado");
            p.setCuidador(cuidador);
        }

        return toDTO(propiedadRepo.save(p));
    }

    // f) Agregar un servicio a una propiedad
    public Object agregarServicio(Long propiedadId, Long servicioId) {
        var prop = propiedadRepo.findById(propiedadId).orElse(null);
        if (prop == null)
            return error("Propiedad no encontrada");

        var serv = servicioRepo.findById(servicioId).orElse(null);
        if (serv == null)
            return error("Servicio no encontrado");

        if (spRepo.existsByPropiedad_IdAndServicio_Id(propiedadId, servicioId))
            return error("Servicio ya asociado a la propiedad");

        var sp = new ServiciosPropiedades();
        sp.setId(new ServiciosPropiedadesId(propiedadId, servicioId));
        sp.setPropiedad(prop);
        sp.setServicio(serv);
        sp.setEstado("ACTIVO");
        spRepo.save(sp);

        return serviciosDePropiedad(propiedadId);
    }

    // h) Desasociar un servicio de una propiedad
    public Object desasociarServicio(Long propiedadId, Long servicioId) {
        var id = new ServiciosPropiedadesId(propiedadId, servicioId);
        var sp = spRepo.findById(id).orElse(null);
        if (sp == null)
            return error("Asociación no encontrada");

        spRepo.delete(sp);
        return serviciosDePropiedad(propiedadId);
    }

    // Listar servicios de una propiedad
    public List<ServicioDTO> serviciosDePropiedad(Long propiedadId) {
        return spRepo.findByPropiedad_Id(propiedadId).stream().map(sp -> {
            Servicio s = sp.getServicio();
            ServicioDTO dto = new ServicioDTO();
            dto.setId(s.getId());
            dto.setNombre(s.getNombre());
            dto.setDescripcion(s.getDescripcion());
            return dto;
        }).collect(Collectors.toList());
    }

    private PropiedadDTO toDTO(Propiedad p) {
        PropiedadDTO dto = new PropiedadDTO();
        dto.setId(p.getId());
        dto.setNombre(p.getNombre());
        dto.setDescripcion(p.getDescripcion());
        dto.setDireccion(p.getDireccion());
        dto.setCapacidad(p.getCapacidad());
        dto.setPrecioPorNoche(p.getPrecioPorNoche());
        if (p.getCuidador() != null) {
            dto.setCuidadorId(p.getCuidador().getId());
            dto.setCuidadorNombre(p.getCuidador().getNombre());
        }
        return dto;
    }

    private Map<String, Object> error(String msg) {
        return Map.of("error", true, "msg", msg);
    }
}
