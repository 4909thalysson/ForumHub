package br.com.alura.forumHub.dto;

import java.time.LocalDateTime;

public record RespostaDTO(
        Long id,
        String mensagem,
        String autorNome,
        Long topicoId,
        LocalDateTime dataCriacao
) {}