package com.petbnb.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.petbnb.entity.Servicio;

public interface ServicioRepository extends JpaRepository<Servicio, Long> {
}
