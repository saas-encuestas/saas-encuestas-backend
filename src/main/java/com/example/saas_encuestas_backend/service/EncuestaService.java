package com.example.saas_encuestas_backend.service;

import com.example.saas_encuestas_backend.dto.request.EncuestaRequest;
import com.example.saas_encuestas_backend.dto.response.EncuestaResponse;

import java.util.List;

public interface EncuestaService {

    EncuestaResponse crear(EncuestaRequest request);

    EncuestaResponse buscarPorId(Long id);

    List<EncuestaResponse> listarTodas();

    List<EncuestaResponse> listarPorUsuario(Long idUsuario);

    EncuestaResponse actualizar(Long id, EncuestaRequest request);

    void eliminar(Long id);
}