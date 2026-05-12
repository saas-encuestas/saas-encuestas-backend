package com.example.saas_encuestas_backend.service;

import com.example.saas_encuestas_backend.dto.request.PreguntaRequest;
import com.example.saas_encuestas_backend.dto.response.PreguntaResponse;

import java.util.List;

public interface PreguntaService {

    PreguntaResponse crear(PreguntaRequest request);

    PreguntaResponse buscarPorId(Long id);

    List<PreguntaResponse> listarPorEncuesta(Long idEncuesta);

    PreguntaResponse actualizar(Long id, PreguntaRequest request);

    void eliminar(Long id);
}