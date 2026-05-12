package com.example.saas_encuestas_backend.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UsuarioResponse {

    private Long idUsuario;
    private String nombreUsuario;
}