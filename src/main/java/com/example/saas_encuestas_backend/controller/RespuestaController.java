package com.example.saas_encuestas_backend.controller;

import com.example.saas_encuestas_backend.dto.request.RespuestaRequest;
import com.example.saas_encuestas_backend.dto.response.RespuestaResponse;
import com.example.saas_encuestas_backend.service.RespuestaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/respuestas")
@RequiredArgsConstructor
public class RespuestaController {

    private final RespuestaService respuestaService;

    @PostMapping
    public ResponseEntity<RespuestaResponse> crear(@Valid @RequestBody RespuestaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(respuestaService.crear(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<RespuestaResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(respuestaService.buscarPorId(id));
    }

    @GetMapping("/pregunta/{idPregunta}")
    public ResponseEntity<List<RespuestaResponse>> listarPorPregunta(@PathVariable Long idPregunta) {
        return ResponseEntity.ok(respuestaService.listarPorPregunta(idPregunta));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RespuestaResponse> actualizar(@PathVariable Long id,
                                                        @Valid @RequestBody RespuestaRequest request) {
        return ResponseEntity.ok(respuestaService.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        respuestaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}