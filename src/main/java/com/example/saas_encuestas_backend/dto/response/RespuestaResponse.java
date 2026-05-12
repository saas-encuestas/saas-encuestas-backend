package com.example.saas_encuestas_backend.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RespuestaResponse {

    private Long idRespuesta;
    private Long idPregunta;
    private Long idUsuario;
    private String textoRespuesta;
    private Integer valorOpcion;
}