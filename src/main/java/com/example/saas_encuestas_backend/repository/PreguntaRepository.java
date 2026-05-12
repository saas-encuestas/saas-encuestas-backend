package com.example.saas_encuestas_backend.repository;

import com.example.saas_encuestas_backend.entity.Pregunta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PreguntaRepository extends JpaRepository<Pregunta, Long> {

    List<Pregunta> findByEncuesta_IdEncuesta(Long idEncuesta);
}