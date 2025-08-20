package com.alura.forum.domain.dto;

import com.alura.forum.domain.Topico;
import com.alura.forum.domain.enums.StatusTopico;

import java.time.LocalDateTime;

public record TopicoDetalhadoDTO(
        Long id,
        String titulo,
        String mensagem,
        LocalDateTime dataCriacao,
        StatusTopico status,
        String autorNome,
        String cursoNome,
        String cursoCategoria
) {
    public TopicoDetalhadoDTO(Topico topico) {
        this(
                topico.getId(),
                topico.getTitulo(),
                topico.getMensagem(),
                topico.getDataCriacao(),
                topico.getStatus(),
                topico.getAutor().getNome(),
                topico.getCurso().getNome(),
                topico.getCurso().getCategoria()
        );
    }
}
