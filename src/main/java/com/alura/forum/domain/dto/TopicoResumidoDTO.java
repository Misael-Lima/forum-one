package com.alura.forum.domain.dto;

import com.alura.forum.domain.Topico;

import java.time.LocalDateTime;

public record TopicoResumidoDTO(
        Long id,
        String titulo,
        String mensagem,
        LocalDateTime dataCriacao,
        String autorNome
) {
    public TopicoResumidoDTO(Topico topico) {
        this(
                topico.getId(),
                topico.getTitulo(),
                topico.getMensagem(),
                topico.getDataCriacao(),
                topico.getAutor().getNome()
        );
    }
}
