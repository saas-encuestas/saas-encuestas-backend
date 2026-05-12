package com.example.saas_encuestas_backend.repository;

import com.example.saas_encuestas_backend.entity.Encuesta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EncuestaRepository extends JpaRepository<Encuesta, Long> {

    List<Encuesta> findByUsuario_IdUsuario(Long idUsuario);
}