package com.example.saas_encuestas_backend.controller;

import com.example.saas_encuestas_backend.dto.request.EncuestaRequest;
import com.example.saas_encuestas_backend.dto.response.EncuestaResponse;
import com.example.saas_encuestas_backend.service.EncuestaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/encuestas")
@RequiredArgsConstructor
public class EncuestaController {

    private final EncuestaService encuestaService;

    @PostMapping
    public ResponseEntity<EncuestaResponse> crear(@Valid @RequestBody EncuestaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(encuestaService.crear(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EncuestaResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(encuestaService.buscarPorId(id));
    }

    @GetMapping
    public ResponseEntity<List<EncuestaResponse>> listarTodas() {
        return ResponseEntity.ok(encuestaService.listarTodas());
    }

    @GetMapping("/usuario/{idUsuario}")
    public ResponseEntity<List<EncuestaResponse>> listarPorUsuario(@PathVariable Long idUsuario) {
        return ResponseEntity.ok(encuestaService.listarPorUsuario(idUsuario));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EncuestaResponse> actualizar(@PathVariable Long id,
                                                       @Valid @RequestBody EncuestaRequest request) {
        return ResponseEntity.ok(encuestaService.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        encuestaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}