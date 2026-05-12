package com.example.saas_encuestas_backend.mapper;

import com.example.saas_encuestas_backend.dto.request.UsuarioRequest;
import com.example.saas_encuestas_backend.dto.response.UsuarioResponse;
import com.example.saas_encuestas_backend.entity.Usuario;
import org.springframework.stereotype.Component;

@Component
public class UsuarioMapper {

    public Usuario toEntity(UsuarioRequest request) {
        return Usuario.builder()
                .nombreUsuario(request.getNombreUsuario())
                .build();
    }

    public UsuarioResponse toResponse(Usuario usuario) {
        return UsuarioResponse.builder()
                .idUsuario(usuario.getIdUsuario())
                .nombreUsuario(usuario.getNombreUsuario())
                .build();
    }

    public void updateEntityFromRequest(UsuarioRequest request, Usuario usuario) {
        usuario.setNombreUsuario(request.getNombreUsuario());
    }
}