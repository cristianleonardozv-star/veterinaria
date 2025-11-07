// FotoPropiedad.java
package com.petbnb.entity;
import jakarta.persistence.*; import lombok.*;
@Data @Entity @Table(name="fotos_propiedades")
public class FotoPropiedad {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @ManyToOne @JoinColumn(name="propiedad_id", nullable=false) private Propiedad propiedad;
  private String url; private String descripcion;
}
