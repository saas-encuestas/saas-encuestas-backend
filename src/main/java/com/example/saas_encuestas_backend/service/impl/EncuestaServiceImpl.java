package com.example.saas_encuestas_backend.service.impl;

import com.example.saas_encuestas_backend.dto.request.EncuestaRequest;
import com.example.saas_encuestas_backend.dto.response.EncuestaResponse;
import com.example.saas_encuestas_backend.entity.Encuesta;
import com.example.saas_encuestas_backend.entity.Usuario;
import com.example.saas_encuestas_backend.exception.ResourceNotFoundException;
import com.example.saas_encuestas_backend.mapper.EncuestaMapper;
import com.example.saas_encuestas_backend.repository.EncuestaRepository;
import com.example.saas_encuestas_backend.repository.UsuarioRepository;
import com.example.saas_encuestas_backend.service.EncuestaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EncuestaServiceImpl implements EncuestaService {

    private final EncuestaRepository encuestaRepository;
    private final UsuarioRepository usuarioRepository;
    private final EncuestaMapper encuestaMapper;

    @Override
    @Transactional
    public EncuestaResponse crear(EncuestaRequest request) {
        Usuario usuario = usuarioRepository.findById(request.getIdUsuario())
                .orElseThrow(() -> new ResourceNotFoundException("Usuario", request.getIdUsuario()));
        Encuesta encuesta = encuestaMapper.toEntity(request, usuario);
        return encuestaMapper.toResponse(encuestaRepository.save(encuesta));
    }

    @Override
    @Transactional(readOnly = true)
    public EncuestaResponse buscarPorId(Long id) {
        Encuesta encuesta = encuestaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Encuesta", id));
        return encuestaMapper.toResponse(encuesta);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EncuestaResponse> listarTodas() {
        return encuestaRepository.findAll()
                .stream()
                .map(encuestaMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<EncuestaResponse> listarPorUsuario(Long idUsuario) {
        return encuestaRepository.findByUsuario_IdUsuario(idUsuario)
                .stream()
                .map(encuestaMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public EncuestaResponse actualizar(Long id, EncuestaRequest request) {
        Encuesta encuesta = encuestaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Encuesta", id));
        Usuario usuario = usuarioRepository.findById(request.getIdUsuario())
                .orElseThrow(() -> new ResourceNotFoundException("Usuario", request.getIdUsuario()));
        encuestaMapper.updateEntityFromRequest(request, encuesta, usuario);
        return encuestaMapper.toResponse(encuestaRepository.save(encuesta));
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        if (!encuestaRepository.existsById(id)) {
            throw new ResourceNotFoundException("Encuesta", id);
        }
        encuestaRepository.deleteById(id);
    }
}