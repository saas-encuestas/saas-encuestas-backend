package com.example.saas_encuestas_backend.service;

import com.example.saas_encuestas_backend.dto.request.UsuarioRequest;
import com.example.saas_encuestas_backend.dto.response.UsuarioResponse;

import java.util.List;

public interface UsuarioService {

    UsuarioResponse crear(UsuarioRequest request);

    UsuarioResponse buscarPorId(Long id);

    List<UsuarioResponse> listarTodos();

    UsuarioResponse actualizar(Long id, UsuarioRequest request);

    void eliminar(Long id);
}