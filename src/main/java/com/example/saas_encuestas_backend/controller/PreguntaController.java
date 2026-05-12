package com.example.saas_encuestas_backend.controller;

import com.example.saas_encuestas_backend.dto.request.PreguntaRequest;
import com.example.saas_encuestas_backend.dto.response.PreguntaResponse;
import com.example.saas_encuestas_backend.service.PreguntaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/preguntas")
@RequiredArgsConstructor
public class PreguntaController {

    private final PreguntaService preguntaService;

    @PostMapping
    public ResponseEntity<PreguntaResponse> crear(@Valid @RequestBody PreguntaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(preguntaService.crear(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PreguntaResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(preguntaService.buscarPorId(id));
    }

    @GetMapping("/encuesta/{idEncuesta}")
    public ResponseEntity<List<PreguntaResponse>> listarPorEncuesta(@PathVariable Long idEncuesta) {
        return ResponseEntity.ok(preguntaService.listarPorEncuesta(idEncuesta));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PreguntaResponse> actualizar(@PathVariable Long id,
                                                       @Valid @RequestBody PreguntaRequest request) {
        return ResponseEntity.ok(preguntaService.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        preguntaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}