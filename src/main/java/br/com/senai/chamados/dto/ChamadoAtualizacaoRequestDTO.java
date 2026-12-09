package br.com.senai.chamados.dto;

import br.com.senai.chamados.enums.Prioridade;
import br.com.senai.chamados.enums.StatusChamado;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ChamadoAtualizacaoRequestDTO(
        @NotBlank String titulo,
        String descricao,
        @NotBlank String local,
        @NotNull Prioridade prioridade,
        @NotNull StatusChamado status,
        @NotNull Long categoriaId
) {
}
