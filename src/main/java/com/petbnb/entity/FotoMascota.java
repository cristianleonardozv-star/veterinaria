// FotoMascota.java
package com.petbnb.entity;
import jakarta.persistence.*; import lombok.*;
@Data @Entity @Table(name="fotos_mascotas")
public class FotoMascota {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @ManyToOne @JoinColumn(name="mascota_id", nullable=false) private Mascota mascota;
  private String url; private String descripcion;
}
