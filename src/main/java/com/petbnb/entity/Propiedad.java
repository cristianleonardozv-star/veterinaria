// Propiedad.java
package com.petbnb.entity;
import jakarta.persistence.*; import lombok.*;
@Data @Entity @Table(name="propiedades")
public class Propiedad {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @ManyToOne @JoinColumn(name="cuidador_id", nullable=false) private Usuario cuidador;
  @Column(nullable=false) private String nombre;
  private String descripcion; private String direccion;
  private Integer capacidad;
  @Column(name="precio_por_noche") private Double precioPorNoche;
}
