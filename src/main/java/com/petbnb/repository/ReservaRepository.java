package com.petbnb.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.petbnb.entity.Reserva;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {
}
