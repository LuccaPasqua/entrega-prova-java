package br.com.senai.chamados.dto;

import jakarta.validation.constraints.NotBlank;

public record CategoriaRequestDTO(
        @NotBlank String nome,
        String descricao
) {
}
