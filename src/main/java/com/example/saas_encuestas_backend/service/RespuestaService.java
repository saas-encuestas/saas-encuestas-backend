package com.example.saas_encuestas_backend.service;

import com.example.saas_encuestas_backend.dto.request.RespuestaRequest;
import com.example.saas_encuestas_backend.dto.response.RespuestaResponse;

import java.util.List;

public interface RespuestaService {

    RespuestaResponse crear(RespuestaRequest request);

    RespuestaResponse buscarPorId(Long id);

    List<RespuestaResponse> listarPorPregunta(Long idPregunta);

    RespuestaResponse actualizar(Long id, RespuestaRequest request);

    void eliminar(Long id);
}