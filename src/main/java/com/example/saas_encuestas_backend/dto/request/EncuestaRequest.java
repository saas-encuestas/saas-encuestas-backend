package com.example.saas_encuestas_backend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class EncuestaRequest {

    @NotBlank(message = "El título es obligatorio")
    @Size(max = 200, message = "El título no debe superar 200 caracteres")
    private String titulo;

    private String descripcion;

    @NotNull(message = "El id de usuario es obligatorio")
    private Long idUsuario;
}