package br.com.senai.chamados.dto;

import br.com.senai.chamados.enums.Prioridade;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ChamadoRequestDTO(
        @NotBlank String titulo,
        String descricao,
        @NotBlank String local,
        @NotNull Prioridade prioridade,
        @NotNull Long categoriaId
) {
}
