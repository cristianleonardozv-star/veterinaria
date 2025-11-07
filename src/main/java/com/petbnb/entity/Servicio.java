// Servicio.java
package com.petbnb.entity;
import jakarta.persistence.*; import lombok.*;
@Data @Entity @Table(name="servicios")
public class Servicio {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @Column(nullable=false) private String nombre;
  private String descripcion;
}
