package com.example.saas_encuestas_backend.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RespuestaRequest {

    @NotNull(message = "El id de pregunta es obligatorio")
    private Long idPregunta;

    private Long idUsuario;

    private String textoRespuesta;

    private Integer valorOpcion;
}