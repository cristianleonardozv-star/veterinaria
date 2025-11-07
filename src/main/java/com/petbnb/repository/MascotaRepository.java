package com.petbnb.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.petbnb.entity.Mascota;

public interface MascotaRepository extends JpaRepository<Mascota, Long> {
    List<Mascota> findByCliente_Id(Long clienteId);
}
