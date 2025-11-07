package com.petbnb.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.petbnb.entity.ServiciosReservas;
import com.petbnb.entity.ServiciosReservasId;

public interface ServiciosReservasRepository extends JpaRepository<ServiciosReservas, ServiciosReservasId> {

    List<ServiciosReservas> findByReserva_Id(Long reservaId);
}
