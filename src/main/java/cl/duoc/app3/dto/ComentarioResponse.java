package cl.duoc.app3.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@NoArgsConstructor 
@AllArgsConstructor 
@Builder
public class ComentarioResponse {
    Long id;
    String username;
    String contenido;

    @JsonProperty("publicacionFk")
    Long publicacion_id;
}