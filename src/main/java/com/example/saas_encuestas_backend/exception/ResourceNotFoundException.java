package com.example.saas_encuestas_backend.exception;

public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String recurso, Long id) {
        super(String.format("%s con id %d no encontrado", recurso, id));
    }
}