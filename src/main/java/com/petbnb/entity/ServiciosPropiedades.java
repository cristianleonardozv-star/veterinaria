// ServiciosPropiedades.java
package com.petbnb.entity;
import jakarta.persistence.*; import lombok.*;
@Data @Entity @Table(name="servicios_propiedades")
public class ServiciosPropiedades {
  @EmbeddedId private ServiciosPropiedadesId id;
  @ManyToOne @MapsId("propiedadId") @JoinColumn(name="propiedad_id") private Propiedad propiedad;
  @ManyToOne @MapsId("servicioId")  @JoinColumn(name="servicio_id")  private Servicio servicio;
  private String estado; // opcional
}
