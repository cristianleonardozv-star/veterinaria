package com.petbnb.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.petbnb.entity.ServiciosPropiedades;
import com.petbnb.entity.ServiciosPropiedadesId;

public interface ServiciosPropiedadesRepository extends JpaRepository<ServiciosPropiedades, ServiciosPropiedadesId> {

    List<ServiciosPropiedades> findByPropiedad_Id(Long propiedadId);

    boolean existsByPropiedad_IdAndServicio_Id(Long propiedadId, Long servicioId);
}
