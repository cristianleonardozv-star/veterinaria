package com.petbnb.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.petbnb.entity.Propiedad;

public interface PropiedadRepository extends JpaRepository<Propiedad, Long> {
}
