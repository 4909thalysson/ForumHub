package br.com.alura.forumHub.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CadastroTopico(
        @NotBlank String titulo,
        @NotBlank String mensagem,
        @NotNull Long cursoId,
        @NotNull Long autorId
) {}