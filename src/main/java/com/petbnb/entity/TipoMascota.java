// TipoMascota.java
package com.petbnb.entity;
import jakarta.persistence.*; import lombok.*;
@Data @Entity @Table(name="tipo_mascotas")
public class TipoMascota {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @Column(nullable=false) private String nombre;
}
