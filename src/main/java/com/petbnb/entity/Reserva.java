// Reserva.java
package com.petbnb.entity;
import java.time.LocalDate; import jakarta.persistence.*; import lombok.*;
@Data @Entity @Table(name="reservas")
public class Reserva {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @ManyToOne @JoinColumn(name="propiedad_id", nullable=false) private Propiedad propiedad;
  @ManyToOne @JoinColumn(name="mascota_id", nullable=false) private Mascota mascota;
  @Column(name="fecha_inicio", nullable=false) private LocalDate fechaInicio;
  @Column(name="fecha_fin", nullable=false) private LocalDate fechaFin;
  private String estado; // PENDIENTE | CONFIRMADA | CANCELADA
}
