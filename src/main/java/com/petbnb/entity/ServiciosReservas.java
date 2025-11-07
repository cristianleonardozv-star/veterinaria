// ServiciosReservas.java
package com.petbnb.entity;
import jakarta.persistence.*; import lombok.*;
@Data @Entity @Table(name="servicios_reservas")
public class ServiciosReservas {
  @EmbeddedId private ServiciosReservasId id;
  @ManyToOne @MapsId("reservaId") @JoinColumn(name="reserva_id") private Reserva reserva;
  @ManyToOne @MapsId("servicioId") @JoinColumn(name="servicio_id") private Servicio servicio;
  private String estado;
}
