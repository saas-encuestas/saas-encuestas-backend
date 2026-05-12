package com.example.saas_encuestas_backend.mapper;

import com.example.saas_encuestas_backend.dto.request.PreguntaRequest;
import com.example.saas_encuestas_backend.dto.response.PreguntaResponse;
import com.example.saas_encuestas_backend.entity.Encuesta;
import com.example.saas_encuestas_backend.entity.Pregunta;
import org.springframework.stereotype.Component;

@Component
public class PreguntaMapper {

    public Pregunta toEntity(PreguntaRequest request, Encuesta encuesta) {
        return Pregunta.builder()
                .encuesta(encuesta)
                .textoPregunta(request.getTextoPregunta())
                .tipo(request.getTipo())
                .build();
    }

    public PreguntaResponse toResponse(Pregunta pregunta) {
        return PreguntaResponse.builder()
                .idPregunta(pregunta.getIdPregunta())
                .idEncuesta(pregunta.getEncuesta().getIdEncuesta())
                .textoPregunta(pregunta.getTextoPregunta())
                .tipo(pregunta.getTipo())
                .build();
    }

    public void updateEntityFromRequest(PreguntaRequest request, Pregunta pregunta, Encuesta encuesta) {
        pregunta.setEncuesta(encuesta);
        pregunta.setTextoPregunta(request.getTextoPregunta());
        pregunta.setTipo(request.getTipo());
    }
}