// Usuario.java
package com.petbnb.entity;
import jakarta.persistence.*; import lombok.*;
@Data @Entity @Table(name="usuarios")
public class Usuario {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @Column(nullable=false) private String nombre;
  private String email; private String telefono; private String direccion;
  @Column(name="tipo_usuario") private String tipoUsuario; // "cliente" | "cuidador"
}
