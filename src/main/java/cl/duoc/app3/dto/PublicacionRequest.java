package cl.duoc.app3.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@NoArgsConstructor 
@AllArgsConstructor 
@Builder 
public class PublicacionRequest {

    @PositiveOrZero (message = "debe ingresar publicacion id")
    Long id;

    @PositiveOrZero (message = "debe ingresar usuario id")
    Long usuarioID;

    @NotBlank (message = "debe ingresar contenido de publicacion")
    String contenido;

    @NotBlank (message = "debe ingresar categoria de publicacion")
    String categoria;
}