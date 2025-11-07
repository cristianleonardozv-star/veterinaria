// ServiciosReservasId.java  (Composite Key)
package com.petbnb.entity;
import java.io.Serializable; import jakarta.persistence.*; import lombok.*;
@Data @NoArgsConstructor @AllArgsConstructor @Embeddable
public class ServiciosReservasId implements Serializable {
  private Long reservaId; private Long servicioId;
}
