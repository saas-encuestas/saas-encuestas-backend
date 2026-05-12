package com.example.saas_encuestas_backend.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PreguntaResponse {

    private Long idPregunta;
    private Long idEncuesta;
    private String textoPregunta;
    private String tipo;
}