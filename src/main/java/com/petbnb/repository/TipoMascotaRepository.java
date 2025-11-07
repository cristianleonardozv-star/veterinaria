package com.petbnb.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.petbnb.entity.TipoMascota;

public interface TipoMascotaRepository extends JpaRepository<TipoMascota, Long> {
}
