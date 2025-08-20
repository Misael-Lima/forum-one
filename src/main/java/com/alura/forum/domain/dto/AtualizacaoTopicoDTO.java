package com.alura.forum.domain.dto;

import jakarta.validation.constraints.NotBlank;

public record AtualizacaoTopicoDTO(
        @NotBlank(message = "O título é obrigatório")
        String titulo,
        
        @NotBlank(message = "A mensagem é obrigatória")
        String mensagem
) {
}
