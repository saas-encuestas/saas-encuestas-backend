package com.example.saas_encuestas_backend.mapper;

import com.example.saas_encuestas_backend.dto.request.EncuestaRequest;
import com.example.saas_encuestas_backend.dto.response.EncuestaResponse;
import com.example.saas_encuestas_backend.entity.Encuesta;
import com.example.saas_encuestas_backend.entity.Usuario;
import org.springframework.stereotype.Component;

@Component
public class EncuestaMapper {

    public Encuesta toEntity(EncuestaRequest request, Usuario usuario) {
        return Encuesta.builder()
                .titulo(request.getTitulo())
                .descripcion(request.getDescripcion())
                .usuario(usuario)
                .build();
    }

    public EncuestaResponse toResponse(Encuesta encuesta) {
        return EncuestaResponse.builder()
                .idEncuesta(encuesta.getIdEncuesta())
                .titulo(encuesta.getTitulo())
                .descripcion(encuesta.getDescripcion())
                .idUsuario(encuesta.getUsuario().getIdUsuario())
                .nombreUsuario(encuesta.getUsuario().getNombreUsuario())
                .build();
    }

    public void updateEntityFromRequest(EncuestaRequest request, Encuesta encuesta, Usuario usuario) {
        encuesta.setTitulo(request.getTitulo());
        encuesta.setDescripcion(request.getDescripcion());
        encuesta.setUsuario(usuario);
    }
}