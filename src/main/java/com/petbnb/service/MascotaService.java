package com.petbnb.service;

import java.util.*;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import com.petbnb.dto.MascotaDTO;
import com.petbnb.entity.Mascota;
import com.petbnb.repository.MascotaRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MascotaService {

    private final MascotaRepository mascotaRepo;

    // b) Buscar una mascota por ID
    public Object buscarPorId(Long id) {
        var m = mascotaRepo.findById(id).orElse(null);
        if (m == null)
            return error("Mascota no encontrada");
        return toDTO(m);
    }

    // g) Listar mascotas de un usuario
    public List<MascotaDTO> listarPorUsuario(Long usuarioId) {
        return mascotaRepo.findByCliente_Id(usuarioId).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    private MascotaDTO toDTO(Mascota m) {
        MascotaDTO dto = new MascotaDTO();
        dto.setId(m.getId());
        dto.setNombre(m.getNombre());
        dto.setClienteId(m.getCliente().getId());
        dto.setClienteNombre(m.getCliente().getNombre());
        dto.setTipoId(m.getTipo().getId());
        dto.setTipoNombre(m.getTipo().getNombre());
        return dto;
    }

    private Map<String, Object> error(String msg) {
        return Map.of("error", true, "msg", msg);
    }
}
