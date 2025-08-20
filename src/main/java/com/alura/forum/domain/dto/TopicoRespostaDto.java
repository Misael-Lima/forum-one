package com.alura.forum.domain.dto;

import com.alura.forum.domain.model.Topico;
import com.alura.forum.domain.model.Topico.StatusTopico;

import java.time.LocalDateTime;

public record TopicoRespostaDto(
        Long id,
        String titulo,
        String mensagem,
        LocalDateTime dataCriacao,
        StatusTopico status,
        String autorNome,
        String cursoNome
) {
    public TopicoRespostaDto(Topico topico) {
        this(
                topico.getId(),
                topico.getTitulo(),
                topico.getMensagem(),
                topico.getDataCriacao(),
                topico.getStatus(),
                topico.getAutor().getNome(),
                topico.getCurso().getNome()
        );
    }
}
