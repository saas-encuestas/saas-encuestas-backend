package com.example.saas_encuestas_backend.service.impl;

import com.example.saas_encuestas_backend.dto.request.RespuestaRequest;
import com.example.saas_encuestas_backend.dto.response.RespuestaResponse;
import com.example.saas_encuestas_backend.entity.Pregunta;
import com.example.saas_encuestas_backend.entity.Respuesta;
import com.example.saas_encuestas_backend.entity.Usuario;
import com.example.saas_encuestas_backend.exception.ResourceNotFoundException;
import com.example.saas_encuestas_backend.mapper.RespuestaMapper;
import com.example.saas_encuestas_backend.repository.PreguntaRepository;
import com.example.saas_encuestas_backend.repository.RespuestaRepository;
import com.example.saas_encuestas_backend.repository.UsuarioRepository;
import com.example.saas_encuestas_backend.service.RespuestaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RespuestaServiceImpl implements RespuestaService {

    private final RespuestaRepository respuestaRepository;
    private final PreguntaRepository preguntaRepository;
    private final UsuarioRepository usuarioRepository;
    private final RespuestaMapper respuestaMapper;

    @Override
    @Transactional
    public RespuestaResponse crear(RespuestaRequest request) {
        Pregunta pregunta = preguntaRepository.findById(request.getIdPregunta())
                .orElseThrow(() -> new ResourceNotFoundException("Pregunta", request.getIdPregunta()));
        Usuario usuario = resolverUsuario(request.getIdUsuario());
        Respuesta respuesta = respuestaMapper.toEntity(request, pregunta, usuario);
        return respuestaMapper.toResponse(respuestaRepository.save(respuesta));
    }

    @Override
    @Transactional(readOnly = true)
    public RespuestaResponse buscarPorId(Long id) {
        Respuesta respuesta = respuestaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Respuesta", id));
        return respuestaMapper.toResponse(respuesta);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RespuestaResponse> listarPorPregunta(Long idPregunta) {
        return respuestaRepository.findByPregunta_IdPregunta(idPregunta)
                .stream()
                .map(respuestaMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public RespuestaResponse actualizar(Long id, RespuestaRequest request) {
        Respuesta respuesta = respuestaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Respuesta", id));
        Pregunta pregunta = preguntaRepository.findById(request.getIdPregunta())
                .orElseThrow(() -> new ResourceNotFoundException("Pregunta", request.getIdPregunta()));
        Usuario usuario = resolverUsuario(request.getIdUsuario());
        respuestaMapper.updateEntityFromRequest(request, respuesta, pregunta, usuario);
        return respuestaMapper.toResponse(respuestaRepository.save(respuesta));
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        if (!respuestaRepository.existsById(id)) {
            throw new ResourceNotFoundException("Respuesta", id);
        }
        respuestaRepository.deleteById(id);
    }

    private Usuario resolverUsuario(Long idUsuario) {
        if (idUsuario == null) return null;
        return usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario", idUsuario));
    }
}