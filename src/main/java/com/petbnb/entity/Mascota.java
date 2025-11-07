// Mascota.java
package com.petbnb.entity;
import jakarta.persistence.*; import lombok.*;
@Data @Entity @Table(name="mascotas")
public class Mascota {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @ManyToOne @JoinColumn(name="cliente_id", nullable=false) private Usuario cliente;
  @Column(nullable=false) private String nombre;
  @ManyToOne @JoinColumn(name="tipo_id", nullable=false) private TipoMascota tipo;
}
