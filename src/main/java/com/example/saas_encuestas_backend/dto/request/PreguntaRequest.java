package com.example.saas_encuestas_backend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PreguntaRequest {

    @NotNull(message = "El id de encuesta es obligatorio")
    private Long idEncuesta;

    @NotBlank(message = "El texto de la pregunta es obligatorio")
    private String textoPregunta;

    @NotBlank(message = "El tipo de pregunta es obligatorio")
    private String tipo;
}