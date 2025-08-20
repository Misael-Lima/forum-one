package com.alura.forum.domain.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "topicos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Topico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String titulo;
    
    private String mensagem;
    
    private LocalDateTime dataCriacao = LocalDateTime.now();
    
    @Enumerated(EnumType.STRING)
    private StatusTopico status = StatusTopico.NAO_RESPONDIDO;
    
    @ManyToOne
    @JoinColumn(name = "autor_id")
    private Usuario autor;
    
    @ManyToOne
    @JoinColumn(name = "curso_id")
    private Curso curso;
    
    public enum StatusTopico {
        NAO_RESPONDIDO,
        NAO_SOLUCIONADO,
        SOLUCIONADO,
        FECHADO
    }
}
