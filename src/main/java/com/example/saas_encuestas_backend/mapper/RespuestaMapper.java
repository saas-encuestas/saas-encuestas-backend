package com.example.saas_encuestas_backend.mapper;

import com.example.saas_encuestas_backend.dto.request.RespuestaRequest;
import com.example.saas_encuestas_backend.dto.response.RespuestaResponse;
import com.example.saas_encuestas_backend.entity.Pregunta;
import com.example.saas_encuestas_backend.entity.Respuesta;
import com.example.saas_encuestas_backend.entity.Usuario;
import org.springframework.stereotype.Component;

@Component
public class RespuestaMapper {

    public Respuesta toEntity(RespuestaRequest request, Pregunta pregunta, Usuario usuario) {
        return Respuesta.builder()
                .pregunta(pregunta)
                .usuario(usuario)
                .textoRespuesta(request.getTextoRespuesta())
                .valorOpcion(request.getValorOpcion())
                .build();
    }

    public RespuestaResponse toResponse(Respuesta respuesta) {
        return RespuestaResponse.builder()
                .idRespuesta(respuesta.getIdRespuesta())
                .idPregunta(respuesta.getPregunta().getIdPregunta())
                .idUsuario(respuesta.getUsuario() != null ? respuesta.getUsuario().getIdUsuario() : null)
                .textoRespuesta(respuesta.getTextoRespuesta())
                .valorOpcion(respuesta.getValorOpcion())
                .build();
    }

    public void updateEntityFromRequest(RespuestaRequest request, Respuesta respuesta, Pregunta pregunta, Usuario usuario) {
        respuesta.setPregunta(pregunta);
        respuesta.setUsuario(usuario);
        respuesta.setTextoRespuesta(request.getTextoRespuesta());
        respuesta.setValorOpcion(request.getValorOpcion());
    }
}