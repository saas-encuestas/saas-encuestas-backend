package com.example.saas_encuestas_backend.service.impl;

import com.example.saas_encuestas_backend.dto.request.PreguntaRequest;
import com.example.saas_encuestas_backend.dto.response.PreguntaResponse;
import com.example.saas_encuestas_backend.entity.Encuesta;
import com.example.saas_encuestas_backend.entity.Pregunta;
import com.example.saas_encuestas_backend.exception.ResourceNotFoundException;
import com.example.saas_encuestas_backend.mapper.PreguntaMapper;
import com.example.saas_encuestas_backend.repository.EncuestaRepository;
import com.example.saas_encuestas_backend.repository.PreguntaRepository;
import com.example.saas_encuestas_backend.service.PreguntaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PreguntaServiceImpl implements PreguntaService {

    private final PreguntaRepository preguntaRepository;
    private final EncuestaRepository encuestaRepository;
    private final PreguntaMapper preguntaMapper;

    @Override
    @Transactional
    public PreguntaResponse crear(PreguntaRequest request) {
        Encuesta encuesta = encuestaRepository.findById(request.getIdEncuesta())
                .orElseThrow(() -> new ResourceNotFoundException("Encuesta", request.getIdEncuesta()));
        Pregunta pregunta = preguntaMapper.toEntity(request, encuesta);
        return preguntaMapper.toResponse(preguntaRepository.save(pregunta));
    }

    @Override
    @Transactional(readOnly = true)
    public PreguntaResponse buscarPorId(Long id) {
        Pregunta pregunta = preguntaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pregunta", id));
        return preguntaMapper.toResponse(pregunta);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PreguntaResponse> listarPorEncuesta(Long idEncuesta) {
        return preguntaRepository.findByEncuesta_IdEncuesta(idEncuesta)
                .stream()
                .map(preguntaMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public PreguntaResponse actualizar(Long id, PreguntaRequest request) {
        Pregunta pregunta = preguntaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pregunta", id));
        Encuesta encuesta = encuestaRepository.findById(request.getIdEncuesta())
                .orElseThrow(() -> new ResourceNotFoundException("Encuesta", request.getIdEncuesta()));
        preguntaMapper.updateEntityFromRequest(request, pregunta, encuesta);
        return preguntaMapper.toResponse(preguntaRepository.save(pregunta));
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        if (!preguntaRepository.existsById(id)) {
            throw new ResourceNotFoundException("Pregunta", id);
        }
        preguntaRepository.deleteById(id);
    }
}