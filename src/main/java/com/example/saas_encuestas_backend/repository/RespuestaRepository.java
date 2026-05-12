package com.example.saas_encuestas_backend.repository;

import com.example.saas_encuestas_backend.entity.Respuesta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RespuestaRepository extends JpaRepository<Respuesta, Long> {

    List<Respuesta> findByPregunta_IdPregunta(Long idPregunta);
}