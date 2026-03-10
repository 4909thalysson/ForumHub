package br.com.alura.forumHub.dto;

public record RespostaRequest(
        String mensagem,
        Long autorId,
        Long topicoId
) {}