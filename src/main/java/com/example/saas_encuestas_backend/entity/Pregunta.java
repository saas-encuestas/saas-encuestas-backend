package com.example.saas_encuestas_backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "pregunta")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Pregunta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idpregunta")
    private Long idPregunta;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idencuesta", nullable = false)
    private Encuesta encuesta;

    @Column(name = "texto_pregunta", nullable = false, columnDefinition = "TEXT")
    private String textoPregunta;

    @Column(name = "tipo", nullable = false, length = 50)
    private String tipo;
}