// ServiciosPropiedadesId.java  (Composite Key)
package com.petbnb.entity;
import java.io.Serializable; import jakarta.persistence.*; import lombok.*;
@Data @NoArgsConstructor @AllArgsConstructor @Embeddable
public class ServiciosPropiedadesId implements Serializable {
  private Long propiedadId; private Long servicioId;
}
