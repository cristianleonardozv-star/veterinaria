package com.petbnb.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.petbnb.entity.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}
