package br.com.alura.forumHub.dto;

public record TopicoResponse(
        Long id,
        String titulo,
        String mensagem,
        Long cursoId
) {}