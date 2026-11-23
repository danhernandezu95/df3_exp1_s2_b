
package cl.duoc.app3.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ComentarioRequest {

    @PositiveOrZero(message = "El comentario ID debe ser cero o positivo")
    Long id;

    @NotBlank(message = "Debe ingresar nombre de usuario")
    String username;

    @NotBlank(message = "Debe ingresar contenido de comentario")
    String contenido;

    @JsonProperty("publicacionFk")
    @NotNull(message = "Debe ingresar el ID de la publicación")
    @PositiveOrZero(message = "El ID de publicación debe ser cero o positivo")
    Long publicacion_id;
}
