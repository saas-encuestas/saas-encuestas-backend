package com.example.saas_encuestas_backend.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class EncuestaResponse {

    private Long idEncuesta;
    private String titulo;
    private String descripcion;
    private Long idUsuario;
    private String nombreUsuario;
}